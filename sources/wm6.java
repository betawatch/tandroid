// default package

import android.content.Context;
import android.media.AudioManager;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wm6 implements m28 {
    public static wm6 Q;
    public int H;
    public volatile boolean I;
    public volatile boolean J;
    public boolean L;
    public Runnable M;
    public Runnable N;
    public ArrayList O;
    public ArrayList P;
    public final TL_stories.StoryItem a;
    public final long b;
    public final int c;
    public final Context d;
    public final int e;
    public final TLRPC.InputGroupCall f;
    public final boolean h;
    public boolean n;
    public TLRPC.GroupCall s;
    public boolean x;
    public TLRPC.GroupCallParticipant y;
    public boolean r = false;
    public boolean w = false;
    public float K = 1.0f;

    public wm6(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.d = context;
        this.e = i;
        this.f = inputGroupCall;
        this.a = storyItem;
        this.b = j;
        this.c = i2;
        this.h = z;
        this.n = z2;
        lk4.b("[LivePlayer] setup to call " + inputGroupCall.id);
        q28.f(i).a(this, q28.y2);
    }

    public static wm6 g(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        wm6 y6aVar;
        if (!z || z2) {
            y6aVar = new y6a(context, i, storyItem, j, i2, z, inputGroupCall, z2, z3);
        } else {
            y6aVar = new f7a(context, i, storyItem, j, i2, true, inputGroupCall, false);
            f7a.c0.add(y6aVar);
            AudioManager audioManager = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        }
        y6aVar.n();
        return y6aVar;
    }

    public final void A() {
        this.M = null;
        if (this.w) {
            return;
        }
        z(a.o());
        ded dedVar = new ded();
        dedVar.call = this.f;
        int i = this.H;
        dedVar.sources.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.e).sendRequest(dedVar, new vm6(this, i, (byte) 0));
    }

    public final void B() {
        this.N = null;
        if (this.w) {
            return;
        }
        qed qedVar = new qed();
        qedVar.call = this.f;
        ConnectionsManager.getInstance(this.e).sendRequest(qedVar, new tm6(this, (byte) 1));
    }

    public final void C(boolean z) {
        if (this.w || this.r == z) {
            return;
        }
        if (this.n && z) {
            return;
        }
        this.r = z;
        q28.f(this.e).k(q28.H2, Long.valueOf(j()));
    }

    public final void E(boolean z) {
        if (this.w) {
            z = false;
        }
        if (this.L != z) {
            this.L = z;
            Runnable runnable = this.M;
            if (!z) {
                if (runnable != null) {
                    an.r(runnable);
                    this.M = null;
                }
                Runnable runnable2 = this.N;
                if (runnable2 != null) {
                    an.r(runnable2);
                    this.N = null;
                    return;
                }
                return;
            }
            if (runnable != null) {
                an.r(runnable);
            }
            um6 um6Var = new um6(this, (byte) 1);
            this.M = um6Var;
            an.i3(um6Var, 4000L);
            Runnable runnable3 = this.N;
            if (runnable3 != null) {
                an.r(runnable3);
            }
            um6 um6Var2 = new um6(this, (byte) 2);
            this.N = um6Var2;
            an.i3(um6Var2, o() ? 5000 : 20000);
        }
    }

    public final void F(float f) {
        hu8 hu8Var;
        float l = Utilities.l(f);
        an6 an6Var = an6.H;
        if (an6Var != null && an6Var.b == this && (hu8Var = an6Var.a) != null && hu8Var.f() && an6Var.a.c != 0) {
            an6 an6Var2 = an6.H;
            l = (an6Var2 == null || !an6Var2.y) ? 1.0f : 0.0f;
        }
        lk4.b("setVolume(" + l + ")");
        if (Math.abs(l - this.K) >= 0.01f) {
            this.K = l;
            if (this.w) {
                return;
            }
            a();
        }
    }

    public final void G() {
        bec becVar = new bec();
        int i = this.e;
        becVar.peer = wp7.w1(i).C1(this.b);
        TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
        becVar.story = tL_storyItemDeleted;
        tL_storyItemDeleted.id = this.c;
        wp7.w1(i).S1().b0(becVar);
        h();
    }

    public abstract void a();

    public boolean b() {
        return false;
    }

    public boolean c() {
        return true;
    }

    public abstract void d();

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.y2) {
            long longValue = ((Long) objArr[0]).longValue();
            TLRPC.GroupCall groupCall = (TLRPC.GroupCall) objArr[1];
            if (this.b == longValue) {
                svd.a(this.s, groupCall);
                this.s = groupCall;
                q28.f(this.e).k(q28.H2, Long.valueOf(groupCall.id));
            }
        }
    }

    public final boolean e() {
        if (this.s == null || o()) {
            return false;
        }
        return !this.s.messages_enabled;
    }

    public final void h() {
        if (this.w) {
            return;
        }
        this.w = true;
        E(false);
        int i = this.e;
        q28.f(i).n(this, q28.y2);
        lk4.b("[LivePlayer] destroyed");
        if (this.x) {
            bfd bfdVar = new bfd();
            bfdVar.call = this.f;
            bfdVar.source = this.H;
            ConnectionsManager.getInstance(i).sendRequest(bfdVar, new tm6(this, (byte) 3));
        }
        t();
        if (Q == this) {
            Q = null;
            q28.f(i).k(q28.H2, Long.valueOf(j()));
        }
    }

    public final boolean i(TLRPC.InputGroupCall inputGroupCall) {
        TLRPC.InputGroupCall inputGroupCall2 = this.f;
        return inputGroupCall2 == inputGroupCall || inputGroupCall2.id == inputGroupCall.id;
    }

    public final long j() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall != null) {
            return groupCall.id;
        }
        TLRPC.InputGroupCall inputGroupCall = this.f;
        if (inputGroupCall != null) {
            return inputGroupCall.id;
        }
        return 0L;
    }

    public final int k() {
        TLRPC.GroupCall groupCall = this.s;
        return (groupCall == null || (groupCall.flags & 16) == 0) ? ConnectionsManager.DEFAULT_DATACENTER_ID : groupCall.stream_dc_id;
    }

    public final TLRPC.Peer l() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall == null) {
            return null;
        }
        return groupCall.default_send_as;
    }

    public final long m() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall == null) {
            return 0L;
        }
        return groupCall.send_paid_messages_stars;
    }

    public void n() {
        if (this.w) {
            return;
        }
        int nextInt = (Utilities.b.nextInt() & ConnectionsManager.DEFAULT_DATACENTER_ID) | 1;
        s(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": " + nextInt + ", \"ssrc-groups\": []}");
    }

    public final boolean o() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall != null && groupCall.creator) {
            return true;
        }
        long j = this.b;
        int i = this.e;
        return j >= 0 ? aee.h(i).e() == j : xg2.w(14, wp7.w1(i).O0(Long.valueOf(-j)));
    }

    public final boolean p() {
        return !this.w && this.r;
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return false;
    }

    public final void s(int i, String str) {
        this.H = i;
        this.I = true;
        zed zedVar = new zed();
        boolean z = !this.n;
        zedVar.muted = z;
        zedVar.video_stopped = z;
        zedVar.call = this.f;
        e1c e1cVar = new e1c();
        zedVar.params = e1cVar;
        e1cVar.data = str;
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        zedVar.join_as = tL_inputPeerUser;
        tL_inputPeerUser.user_id = aee.h(k5.a(this.e).a).e();
        ConnectionsManager.getInstance(this.e).sendRequest(zedVar, new vm6(this, i, (byte) 1));
    }

    public abstract void t();

    public abstract void x();

    public abstract void y(e1c e1cVar, boolean z);

    public abstract void z(boolean z);

    public void H() {
    }

    public void f() {
    }

    public void u() {
    }

    public void v() {
    }

    public void D(boolean z) {
    }

    public void w(TLRPC.TL_error tL_error) {
    }
}
