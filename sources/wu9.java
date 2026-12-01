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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wu9 extends dd6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean O;
    public NativeInstance P;
    public final tu9 Q;
    public boolean R;
    public long S;
    public boolean T;
    public final HashSet U;
    public lw9 V;
    public mw9 W;
    public boolean X;
    public s01 Y;
    public volatile boolean Z;
    public String a0;
    public VideoSink b0;

    public wu9(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        super(context, i, storyItem, j, i2, z, inputGroupCall, z2);
        this.O = false;
        this.U = new HashSet();
        this.R = z3;
        tu9 tu9Var = new tu9(this);
        this.Q = tu9Var;
        if (z2) {
            this.S = NativeInstance.createVideoCapturer(tu9Var, z3 ? 1 : 0);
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
            TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = tL_groupCallParticipantVideo.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = tL_groupCallParticipantVideoSourceGroup.semantics;
            ssrcGroup.ssrcs = new int[tL_groupCallParticipantVideoSourceGroup.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = tL_groupCallParticipantVideoSourceGroup.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    @Override // dd6
    public final void D(boolean z) {
        if (!this.n || this.O == z) {
            return;
        }
        this.O = z;
        NativeInstance nativeInstance = this.P;
        if (nativeInstance != null) {
            nativeInstance.setMuteMicrophone(z);
        }
    }

    @Override // dd6
    public final void H() {
        if (this.n) {
            long j = this.S;
            boolean z = !this.R;
            this.R = z;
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
            this.T = audioManager.requestAudioFocus(this, 0, 2) == 1;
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
                    this.U.add(Integer.valueOf(iArr[i2]));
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
        if (this.b0 == videoSink) {
            return;
        }
        this.b0 = videoSink;
        this.Q.setTarget(videoSink);
    }

    public final void M() {
        s01 s01Var = this.Y;
        if (s01Var != null) {
            s01Var.k();
            this.Y = null;
        }
        this.Z = false;
        if (this.P != null) {
            aq3 aq3Var = Utilities.e;
            NativeInstance nativeInstance = this.P;
            Objects.requireNonNull(nativeInstance);
            aq3Var.c(new ou9(nativeInstance, (byte) 0));
            this.U.clear();
            this.P = null;
        }
        lw9 lw9Var = this.V;
        if (lw9Var != null) {
            mw9 mw9Var = this.W;
            kpc kpcVar = mw9Var != null ? new kpc(mw9Var, (byte) 5) : null;
            if (!lw9Var.b.post(new ew9(lw9Var, kpcVar, (byte) 1)) && kpcVar != null) {
                kpcVar.run();
            }
            this.V = null;
            this.W = null;
        }
        this.X = false;
    }

    public final void N() {
        if (this.Y == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = this.a0;
        if (str != null) {
            arrayList.add(new g01(str, 2));
        }
        s01 s01Var = this.Y;
        s01Var.getClass();
        s01Var.b.post(new j30(s01Var, new ArrayList(arrayList), (byte) 25));
    }

    @Override // dd6
    public final void a() {
        lw9 lw9Var = this.V;
        if (lw9Var != null) {
            lw9Var.b.post(new gt(lw9Var, this.H, (byte) 5));
        }
        if (this.P != null) {
            Iterator it = this.U.iterator();
            while (it.hasNext()) {
                this.P.setVolume(((Integer) it.next()).intValue(), this.H);
            }
        }
    }

    @Override // dd6
    public final boolean b() {
        TLRPC.GroupCall groupCall;
        return (this.w || this.n || !this.r || dd6.N != null || (groupCall = this.s) == null || groupCall.rtmp_stream || !groupCall.creator) ? false : true;
    }

    @Override // dd6
    public final boolean c() {
        return this.P != null;
    }

    @Override // dd6
    public final void d() {
        L(null);
    }

    @Override // dd6
    public final void f() {
        if (this.n) {
            return;
        }
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        j1f.b(strArr, strArr, new km9(this, (byte) 1));
    }

    @Override // dd6
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(dqc.d("live_" + this.f.id), 0L, false, vja.E0, new su9(this), new ze8((byte) 29), new su9(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.P = makeGroup;
        makeGroup.setBroadcastStateCallback(new pu9(this, makeGroup));
        this.P.setOnStateUpdatedListener(new uu9(this));
        this.P.resetGroupInstance(false, false);
    }

    @Override // dd6
    public final boolean r() {
        return this.n && this.O;
    }

    @Override // dd6
    public final void t() {
        if (this.n) {
            this.Q.setTarget(null);
            NativeInstance.destroyVideoCapturer(this.S);
        }
        M();
        if (this.T) {
            ((AudioManager) this.d.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).abandonAudioFocus(this);
            this.T = false;
        }
        if (this.n) {
            VoipAudioManager.get().setSpeakerphoneOn(false);
        }
    }

    @Override // dd6
    public final void u() {
        if (this.Z) {
            this.Z = false;
            s01 s01Var = this.Y;
            if (s01Var != null) {
                Handler handler = s01Var.b;
                j01 j01Var = s01Var.d;
                Objects.requireNonNull(j01Var);
                handler.post(new sz0(j01Var, (byte) 7));
            }
        }
    }

    @Override // dd6
    public final void x() {
        M();
        n();
    }

    @Override // dd6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        if (tL_dataJSON == null || tL_dataJSON.data.startsWith("{\"stream\":true")) {
            NativeInstance nativeInstance = this.P;
            if (nativeInstance != null) {
                nativeInstance.prepareForStream(z);
            }
        } else {
            NativeInstance nativeInstance2 = this.P;
            if (nativeInstance2 != null) {
                nativeInstance2.setJoinResponsePayload(tL_dataJSON.data);
            }
        }
        if (this.n) {
            this.P.setMuteMicrophone(this.O);
            this.P.activateVideoCapturer(this.S);
            this.P.setupOutgoingVideoCreated(this.S);
            return;
        }
        byte b = 0;
        if (z) {
            gl.d3(new qu9(this, b));
            return;
        }
        if (this.Z) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = this.y;
        if (groupCallParticipant == null) {
            TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
            getgroupcall.call = this.f;
            getgroupcall.limit = 10;
            ConnectionsManager.getInstance(this.e).sendRequest(getgroupcall, new ru9(this, b));
            return;
        }
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = groupCallParticipant.video;
        if (tL_groupCallParticipantVideo == null) {
            gl.d3(new qu9(this, (byte) 1));
            return;
        }
        NativeInstance nativeInstance3 = this.P;
        String str = tL_groupCallParticipantVideo.endpoint;
        NativeInstance.SsrcGroup[] J = J(tL_groupCallParticipantVideo);
        K(J);
        nativeInstance3.addIncomingVideoOutput(2, str, J, this.Q, bh3.n(this.y.peer));
        gl.d3(new iq9(this, this.y.video.endpoint, (byte) 11));
    }

    @Override // dd6
    public final void z(boolean z) {
        lw9 lw9Var = this.V;
        if (lw9Var != null) {
            lw9Var.k(z);
        }
        s01 s01Var = this.Y;
        if (s01Var != null) {
            s01Var.b.post(new agc((byte) 6, s01Var, z));
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
    }
}
