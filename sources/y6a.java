// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y6a extends wm6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean R;
    public NativeInstance S;
    public final v6a T;
    public boolean U;
    public long V;
    public boolean W;
    public final HashSet X;
    public m8a Y;
    public n8a Z;
    public boolean a0;
    public y21 b0;
    public volatile boolean c0;
    public String d0;
    public VideoSink e0;

    public y6a(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        super(context, i, storyItem, j, i2, z, inputGroupCall, z2);
        this.R = false;
        this.X = new HashSet();
        this.U = z3;
        v6a v6aVar = new v6a(this);
        this.T = v6aVar;
        if (z2) {
            this.V = NativeInstance.createVideoCapturer(v6aVar, z3 ? 1 : 0);
        }
        I();
    }

    public static NativeInstance.SsrcGroup[] J(TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo) {
        if (tL_groupCallParticipantVideo.source_groups.isEmpty()) {
            return null;
        }
        int size = tL_groupCallParticipantVideo.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            e2c e2cVar = tL_groupCallParticipantVideo.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = e2cVar.semantics;
            ssrcGroup.ssrcs = new int[e2cVar.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = e2cVar.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    @Override // wm6
    public final void D(boolean z) {
        if (!this.n || this.R == z) {
            return;
        }
        this.R = z;
        NativeInstance nativeInstance = this.S;
        if (nativeInstance != null) {
            nativeInstance.setMuteMicrophone(z);
        }
    }

    @Override // wm6
    public final void H() {
        if (this.n) {
            long j = this.V;
            boolean z = !this.U;
            this.U = z;
            NativeInstance.switchCameraCapturer(j, z);
        }
    }

    public final void I() {
        CallAudioDevice.setPlayoutUsage(1);
        AudioManager audioManager = (AudioManager) this.d.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (this.h) {
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else if (this.n) {
            audioManager.setMode(3);
            this.W = audioManager.requestAudioFocus(this, 0, 2) == 1;
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            audioManager.setBluetoothScoOn(false);
            voipAudioManager.setSpeakerphoneOn(true);
        }
    }

    public final void K(NativeInstance.SsrcGroup[] ssrcGroupArr) {
        int i = 0;
        while (true) {
            if (i >= (ssrcGroupArr == null ? 0 : ssrcGroupArr.length)) {
                break;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    this.X.add(Integer.valueOf(iArr[i2]));
                    i2++;
                }
            }
            i++;
        }
        if (this.w) {
            return;
        }
        a();
    }

    public final void L(VideoSink videoSink) {
        if (this.e0 == videoSink) {
            return;
        }
        this.e0 = videoSink;
        this.T.setTarget(videoSink);
    }

    public final void M() {
        y21 y21Var = this.b0;
        if (y21Var != null) {
            y21Var.k();
            this.b0 = null;
        }
        this.c0 = false;
        if (this.S != null) {
            iv3 iv3Var = Utilities.e;
            NativeInstance nativeInstance = this.S;
            Objects.requireNonNull(nativeInstance);
            iv3Var.b(new r6a(nativeInstance, (byte) 0));
            this.X.clear();
            this.S = null;
        }
        m8a m8aVar = this.Y;
        if (m8aVar != null) {
            n8a n8aVar = this.Z;
            xpe xpeVar = n8aVar != null ? new xpe(n8aVar, (byte) 3) : null;
            if (!m8aVar.b.post(new e8a(m8aVar, xpeVar, (byte) 1)) && xpeVar != null) {
                xpeVar.run();
            }
            this.Y = null;
            this.Z = null;
        }
        this.a0 = false;
    }

    public final void N() {
        if (this.b0 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = this.d0;
        if (str != null) {
            arrayList.add(new m21(str, 2));
        }
        y21 y21Var = this.b0;
        y21Var.getClass();
        y21Var.b.post(new y20(y21Var, new ArrayList(arrayList), (byte) 28));
    }

    @Override // wm6
    public final void a() {
        m8a m8aVar = this.Y;
        if (m8aVar != null) {
            m8aVar.b.post(new gv(m8aVar, this.K, (byte) 6));
        }
        if (this.S != null) {
            Iterator it = this.X.iterator();
            while (it.hasNext()) {
                this.S.setVolume(((Integer) it.next()).intValue(), this.K);
            }
        }
    }

    @Override // wm6
    public final boolean b() {
        TLRPC.GroupCall groupCall;
        return (this.w || this.n || !this.r || wm6.Q != null || (groupCall = this.s) == null || groupCall.rtmp_stream || !groupCall.creator) ? false : true;
    }

    @Override // wm6
    public final boolean c() {
        return this.S != null;
    }

    @Override // wm6
    public final void d() {
        L(null);
    }

    @Override // wm6
    public final void f() {
        if (this.n) {
            return;
        }
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        a2h.b(strArr, strArr, new sw9(this, (byte) 2));
    }

    @Override // wm6
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(wpe.d("live_" + this.f.id), 0L, false, pwa.E0, new u6a(this), new ku9((byte) 8), new u6a(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.S = makeGroup;
        makeGroup.setBroadcastStateCallback(new s6a(this, makeGroup));
        this.S.setOnStateUpdatedListener(new w6a(this));
        this.S.resetGroupInstance(false, false);
    }

    @Override // wm6
    public final boolean r() {
        return this.n && this.R;
    }

    @Override // wm6
    public final void t() {
        if (this.n) {
            this.T.setTarget(null);
            NativeInstance.destroyVideoCapturer(this.V);
        }
        M();
        if (this.W) {
            ((AudioManager) this.d.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).abandonAudioFocus(this);
            this.W = false;
        }
        if (this.n) {
            VoipAudioManager.get().setSpeakerphoneOn(false);
        }
    }

    @Override // wm6
    public final void u() {
        if (this.c0) {
            this.c0 = false;
            y21 y21Var = this.b0;
            if (y21Var != null) {
                Handler handler = y21Var.b;
                p21 p21Var = y21Var.d;
                Objects.requireNonNull(p21Var);
                handler.post(new y11(p21Var, (byte) 7));
            }
        }
    }

    @Override // wm6
    public final void x() {
        M();
        n();
    }

    @Override // wm6
    public final void y(e1c e1cVar, boolean z) {
        if (e1cVar == null || e1cVar.data.startsWith("{\"stream\":true")) {
            NativeInstance nativeInstance = this.S;
            if (nativeInstance != null) {
                nativeInstance.prepareForStream(z);
            }
        } else {
            NativeInstance nativeInstance2 = this.S;
            if (nativeInstance2 != null) {
                nativeInstance2.setJoinResponsePayload(e1cVar.data);
            }
        }
        if (this.n) {
            this.S.setMuteMicrophone(this.R);
            this.S.activateVideoCapturer(this.V);
            this.S.setupOutgoingVideoCreated(this.V);
            return;
        }
        if (z) {
            an.h3(new t6a(this, (byte) 0));
            return;
        }
        if (this.c0) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = this.y;
        if (groupCallParticipant == null) {
            qed qedVar = new qed();
            qedVar.call = this.f;
            qedVar.limit = 10;
            ConnectionsManager.getInstance(this.e).sendRequest(qedVar, new jk5(this, (byte) 29));
            return;
        }
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = groupCallParticipant.video;
        if (tL_groupCallParticipantVideo == null) {
            an.h3(new t6a(this, (byte) 1));
            return;
        }
        NativeInstance nativeInstance3 = this.S;
        String str = tL_groupCallParticipantVideo.endpoint;
        NativeInstance.SsrcGroup[] J = J(tL_groupCallParticipantVideo);
        K(J);
        nativeInstance3.addIncomingVideoOutput(2, str, J, this.T, cm3.n(this.y.peer));
        an.h3(new wz9(this, this.y.video.endpoint, (byte) 13));
    }

    @Override // wm6
    public final void z(boolean z) {
        m8a m8aVar = this.Y;
        if (m8aVar != null) {
            m8aVar.k(z);
        }
        y21 y21Var = this.b0;
        if (y21Var != null) {
            y21Var.b.post(new zde((byte) 6, y21Var, z));
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
    }
}
