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
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zp9 extends gb6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean R;
    public NativeInstance S;
    public final xp9 T;
    public boolean U;
    public long V;
    public boolean W;
    public final HashSet X;
    public ir9 Y;
    public jr9 Z;
    public boolean a0;
    public i11 b0;
    public volatile boolean c0;
    public String d0;
    public VideoSink e0;

    public zp9(Context context, int i, i0d i0dVar, long j, int i2, boolean z, j0c j0cVar, boolean z2, boolean z3) {
        super(context, i, i0dVar, j, i2, z, j0cVar, z2);
        this.R = false;
        this.X = new HashSet();
        this.U = z3;
        xp9 xp9Var = new xp9(this);
        this.T = xp9Var;
        if (z2) {
            this.V = NativeInstance.createVideoCapturer(xp9Var, z3 ? 1 : 0);
        }
        I();
    }

    public static NativeInstance.SsrcGroup[] J(qwb qwbVar) {
        if (qwbVar.source_groups.isEmpty()) {
            return null;
        }
        int size = qwbVar.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            rwb rwbVar = qwbVar.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = rwbVar.semantics;
            ssrcGroup.ssrcs = new int[rwbVar.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = rwbVar.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    @Override // gb6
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

    @Override // gb6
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
        i11 i11Var = this.b0;
        if (i11Var != null) {
            i11Var.k();
            this.b0 = null;
        }
        this.c0 = false;
        if (this.S != null) {
            kp3 kp3Var = Utilities.e;
            NativeInstance nativeInstance = this.S;
            Objects.requireNonNull(nativeInstance);
            kp3Var.b(new tp9(nativeInstance, (byte) 0));
            this.X.clear();
            this.S = null;
        }
        ir9 ir9Var = this.Y;
        if (ir9Var != null) {
            jr9 jr9Var = this.Z;
            fpf fpfVar = jr9Var != null ? new fpf(jr9Var, (byte) 10) : null;
            if (!ir9Var.b.post(new br9(ir9Var, fpfVar, (byte) 1)) && fpfVar != null) {
                fpfVar.run();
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
            arrayList.add(new w01(str, 2));
        }
        i11 i11Var = this.b0;
        i11Var.getClass();
        i11Var.b.post(new d20(i11Var, new ArrayList(arrayList), (byte) 28));
    }

    @Override // gb6
    public final void a() {
        ir9 ir9Var = this.Y;
        if (ir9Var != null) {
            ir9Var.b.post(new tu(ir9Var, this.K, (byte) 6));
        }
        if (this.S != null) {
            Iterator it = this.X.iterator();
            while (it.hasNext()) {
                this.S.setVolume(((Integer) it.next()).intValue(), this.K);
            }
        }
    }

    @Override // gb6
    public final boolean b() {
        lwb lwbVar;
        return (this.w || this.n || !this.r || gb6.Q != null || (lwbVar = this.s) == null || lwbVar.rtmp_stream || !lwbVar.creator) ? false : true;
    }

    @Override // gb6
    public final boolean c() {
        return this.S != null;
    }

    @Override // gb6
    public final void d() {
        L(null);
    }

    @Override // gb6
    public final void f() {
        if (this.n) {
            return;
        }
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        s6i.b(strArr, strArr, new tg9(this, (byte) 2));
    }

    @Override // gb6
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(efi.d("live_" + this.f.id), 0L, false, yda.E0, new wp9(this), new bl9((byte) 7), new wp9(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.S = makeGroup;
        makeGroup.setBroadcastStateCallback(new up9(this, makeGroup));
        this.S.setOnStateUpdatedListener(new yp9(this));
        this.S.resetGroupInstance(false, false);
    }

    @Override // gb6
    public final boolean r() {
        return this.n && this.R;
    }

    @Override // gb6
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

    @Override // gb6
    public final void u() {
        if (this.c0) {
            this.c0 = false;
            i11 i11Var = this.b0;
            if (i11Var != null) {
                Handler handler = i11Var.b;
                z01 z01Var = i11Var.d;
                Objects.requireNonNull(z01Var);
                handler.post(new i01(z01Var, (byte) 7));
            }
        }
    }

    @Override // gb6
    public final void x() {
        M();
        n();
    }

    @Override // gb6
    public final void y(vpb vpbVar, boolean z) {
        if (vpbVar == null || vpbVar.data.startsWith("{\"stream\":true")) {
            NativeInstance nativeInstance = this.S;
            if (nativeInstance != null) {
                nativeInstance.prepareForStream(z);
            }
        } else {
            NativeInstance nativeInstance2 = this.S;
            if (nativeInstance2 != null) {
                nativeInstance2.setJoinResponsePayload(vpbVar.data);
            }
        }
        if (this.n) {
            this.S.setMuteMicrophone(this.R);
            this.S.activateVideoCapturer(this.V);
            this.S.setupOutgoingVideoCreated(this.V);
            return;
        }
        if (z) {
            pm.h3(new vp9(this, (byte) 0));
            return;
        }
        if (this.c0) {
            return;
        }
        pwb pwbVar = this.y;
        if (pwbVar == null) {
            eke ekeVar = new eke();
            ekeVar.call = this.f;
            ekeVar.limit = 10;
            ConnectionsManager.getInstance(this.e).sendRequest(ekeVar, new df5(this, (byte) 28));
            return;
        }
        qwb qwbVar = pwbVar.video;
        if (qwbVar == null) {
            pm.h3(new vp9(this, (byte) 1));
            return;
        }
        NativeInstance nativeInstance3 = this.S;
        String str = qwbVar.endpoint;
        NativeInstance.SsrcGroup[] J = J(qwbVar);
        K(J);
        nativeInstance3.addIncomingVideoOutput(2, str, J, this.T, pth.n(this.y.peer));
        pm.h3(new hf9(this, this.y.video.endpoint, (byte) 18));
    }

    @Override // gb6
    public final void z(boolean z) {
        ir9 ir9Var = this.Y;
        if (ir9Var != null) {
            ir9Var.k(z);
        }
        i11 i11Var = this.b0;
        if (i11Var != null) {
            i11Var.b.post(new xhf(i11Var, z, (byte) 6));
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
    }
}
