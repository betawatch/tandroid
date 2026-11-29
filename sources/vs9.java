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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vs9 extends wb6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean O;
    public NativeInstance P;
    public final ss9 Q;
    public boolean R;
    public long S;
    public boolean T;
    public final HashSet U;
    public ku9 V;
    public lu9 W;
    public boolean X;
    public g11 Y;
    public volatile boolean Z;
    public String a0;
    public VideoSink b0;

    public vs9(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        super(context, i, storyItem, j, i2, z, inputGroupCall, z2);
        this.O = false;
        this.U = new HashSet();
        this.R = z3;
        ss9 ss9Var = new ss9(this);
        this.Q = ss9Var;
        if (z2) {
            this.S = NativeInstance.createVideoCapturer(ss9Var, z3 ? 1 : 0);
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

    @Override // wb6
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

    @Override // wb6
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
        CallAudioDevice.setPlayoutStreamType(TLObject.FLAG_31);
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
        g11 g11Var = this.Y;
        if (g11Var != null) {
            g11Var.k();
            this.Y = null;
        }
        this.Z = false;
        if (this.P != null) {
            aq3 aq3Var = Utilities.e;
            NativeInstance nativeInstance = this.P;
            Objects.requireNonNull(nativeInstance);
            aq3Var.c(new ns9(nativeInstance, (byte) 0));
            this.U.clear();
            this.P = null;
        }
        ku9 ku9Var = this.V;
        if (ku9Var != null) {
            lu9 lu9Var = this.W;
            boc bocVar = lu9Var != null ? new boc(lu9Var, (byte) 3) : null;
            if (!ku9Var.b.post(new du9(ku9Var, bocVar, (byte) 1)) && bocVar != null) {
                bocVar.run();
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
            arrayList.add(new u01(str, 2));
        }
        g11 g11Var = this.Y;
        g11Var.getClass();
        g11Var.b.post(new x30(g11Var, new ArrayList(arrayList), (byte) 26));
    }

    @Override // wb6
    public final void a() {
        ku9 ku9Var = this.V;
        if (ku9Var != null) {
            ku9Var.b.post(new iu(ku9Var, this.H, (byte) 5));
        }
        if (this.P != null) {
            Iterator it = this.U.iterator();
            while (it.hasNext()) {
                this.P.setVolume(((Integer) it.next()).intValue(), this.H);
            }
        }
    }

    @Override // wb6
    public final boolean b() {
        TLRPC.GroupCall groupCall;
        return (this.w || this.n || !this.r || wb6.N != null || (groupCall = this.s) == null || groupCall.rtmp_stream || !groupCall.creator) ? false : true;
    }

    @Override // wb6
    public final boolean c() {
        return this.P != null;
    }

    @Override // wb6
    public final void d() {
        L(null);
    }

    @Override // wb6
    public final void f() {
        if (this.n) {
            return;
        }
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        wye.b(strArr, strArr, new kk9(this, (byte) 1));
    }

    @Override // wb6
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(aoc.d("live_" + this.f.id), 0L, false, rha.E0, new rs9(this), new vr8((byte) 24), new rs9(this), false, 0, GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.P = makeGroup;
        makeGroup.setBroadcastStateCallback(new os9(this, makeGroup));
        this.P.setOnStateUpdatedListener(new ts9(this));
        this.P.resetGroupInstance(false, false);
    }

    @Override // wb6
    public final boolean r() {
        return this.n && this.O;
    }

    @Override // wb6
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

    @Override // wb6
    public final void u() {
        if (this.Z) {
            this.Z = false;
            g11 g11Var = this.Y;
            if (g11Var != null) {
                Handler handler = g11Var.b;
                x01 x01Var = g11Var.d;
                Objects.requireNonNull(x01Var);
                handler.post(new g01(x01Var, (byte) 7));
            }
        }
    }

    @Override // wb6
    public final void x() {
        M();
        n();
    }

    @Override // wb6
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
            hm.c3(new ps9(this, b));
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
            ConnectionsManager.getInstance(this.e).sendRequest(getgroupcall, new qs9(this, b));
            return;
        }
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = groupCallParticipant.video;
        if (tL_groupCallParticipantVideo == null) {
            hm.c3(new ps9(this, (byte) 1));
            return;
        }
        NativeInstance nativeInstance3 = this.P;
        String str = tL_groupCallParticipantVideo.endpoint;
        NativeInstance.SsrcGroup[] J = J(tL_groupCallParticipantVideo);
        K(J);
        nativeInstance3.addIncomingVideoOutput(2, str, J, this.Q, fh3.n(this.y.peer));
        hm.c3(new op9(this, this.y.video.endpoint, (byte) 8));
    }

    @Override // wb6
    public final void z(boolean z) {
        ku9 ku9Var = this.V;
        if (ku9Var != null) {
            ku9Var.k(z);
        }
        g11 g11Var = this.Y;
        if (g11Var != null) {
            g11Var.b.post(new zdc((byte) 6, g11Var, z));
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
    }
}
