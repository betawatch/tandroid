// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xi2 implements s83, me2, mx9, na4, oa4, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public xi2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                break;
            case 3:
            default:
                this.b = 0L;
                break;
            case 4:
                this.c = DesugarCollections.synchronizedList(new ArrayList());
                break;
        }
    }

    @Override // oa4
    public final void A() {
        ((oa4) this.c).A();
    }

    public final void B() {
        this.b = 0L;
        xi2 xi2Var = (xi2) this.c;
        if (xi2Var != null) {
            xi2Var.B();
        }
    }

    public final void C(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            s();
            ((xi2) this.c).C(i - 64);
        }
    }

    @Override // s83
    public final long I(long j, long j2) {
        qj2 qj2Var = (qj2) this.c;
        return wkc.f(qj2Var.e, j + this.b, true);
    }

    @Override // s83
    public final boolean R() {
        return true;
    }

    @Override // s83
    public final long U() {
        return 0L;
    }

    @Override // s83
    public final long X(long j) {
        return ((qj2) this.c).a;
    }

    @Override // s83
    public final long Z(long j, long j2) {
        return ((qj2) this.c).a;
    }

    public final void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        xi2 xi2Var = (xi2) this.c;
        if (xi2Var != null) {
            xi2Var.a(i - 64);
        }
    }

    @Override // na4
    public final void b(int i, int i2, byte[] bArr) {
        ((md3) this.c).d(bArr, i, i2, false);
    }

    @Override // na4
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((md3) this.c).c(bArr, 0, i2, z);
    }

    @Override // na4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((md3) this.c).d(bArr, i, i2, z);
    }

    @Override // s83
    public final long e(long j) {
        return ((qj2) this.c).e[(int) j] - this.b;
    }

    @Override // na4
    public final long f() {
        return ((md3) this.c).f() - this.b;
    }

    @Override // na4
    public final void g(int i) {
        ((md3) this.c).a(i, false);
    }

    @Override // na4
    public final long getLength() {
        return ((md3) this.c).c - this.b;
    }

    @Override // na4
    public final long getPosition() {
        return ((md3) this.c).d - this.b;
    }

    @Override // me2
    public final void h() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        l8c l8cVar = new l8c(bundle);
        l8cVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        l8cVar.e = profileActivity.n5;
        profileActivity.presentFragment(l8cVar);
    }

    @Override // na4
    public final void i() {
        ((md3) this.c).f = 0;
    }

    @Override // s83
    public final long j(long j, long j2) {
        return ((qj2) this.c).d[(int) j];
    }

    @Override // mx9
    public final void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((zv9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // me2
    public final void l() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            m41.A(profileActivity, z, null).j();
        }
        profileActivity.Z3();
        profileActivity.l4(true);
    }

    @Override // na4
    public final void m(int i) {
        ((md3) this.c).l(i, false);
    }

    @Override // oa4
    public final jac m0(int i, int i2) {
        return ((oa4) this.c).m0(i, i2);
    }

    @Override // me2
    public final void n() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = j07.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new k39(k, profileActivity.A0));
        }
    }

    @Override // mx9
    public final void o(MediaFormat mediaFormat) {
        ((zv9) this.c).n(mediaFormat, true);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 9:
                int statusCode = exc instanceof ap ? ((ap) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((yh9) ((kv9) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((tnd) it.next()).b(j, statusCode, null);
                }
                break;
            case 10:
                ((wbf) this.c).b.set(this.b);
                break;
            case 11:
                ((wbf) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((vec) this.c).c).set(this.b);
                break;
        }
    }

    @Override // me2
    public final void p() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = xi7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(cx7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + cx7.p(j, profileActivity.g1, false), z2).apply();
        if (m41.a(profileActivity)) {
            m41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    public final int q(int i) {
        xi2 xi2Var = (xi2) this.c;
        if (xi2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + xi2Var.q(i - 64);
    }

    @Override // s83
    public final long r(long j, long j2) {
        return 0L;
    }

    @Override // i93
    public final int read(byte[] bArr, int i, int i2) {
        return ((md3) this.c).read(bArr, i, i2);
    }

    @Override // na4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((md3) this.c).c(bArr, i, i2, false);
    }

    public final void s() {
        if (((xi2) this.c) == null) {
            this.c = new xi2((byte) 0);
        }
    }

    @Override // me2
    public final void t(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                l();
            }
            if (m41.a(profileActivity)) {
                m41.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.s7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (m41.a(profileActivity)) {
            m41.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.Z3();
        profileActivity.l4(true);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((xi2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((xi2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // s83
    public final long u(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // s83
    public final ua9 v(long j) {
        return new ua9(((qj2) this.c).c[(int) j], r6.b[r7], null);
    }

    public final void w(hq7 hq7Var) {
        this.b++;
        Thread thread = new Thread(hq7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(hq7Var);
        thread.start();
    }

    public final boolean x(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        s();
        return ((xi2) this.c).x(i - 64);
    }

    @Override // oa4
    public final void x0(w6a w6aVar) {
        ((oa4) this.c).x0(new q8b(this, w6aVar, w6aVar));
    }

    public final void y(int i, boolean z) {
        if (i >= 64) {
            s();
            ((xi2) this.c).y(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            C(i);
        } else {
            a(i);
        }
        if (z2 || ((xi2) this.c) != null) {
            s();
            ((xi2) this.c).y(0, z2);
        }
    }

    public final boolean z(int i) {
        if (i >= 64) {
            s();
            return ((xi2) this.c).z(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        xi2 xi2Var = (xi2) this.c;
        if (xi2Var != null) {
            if (xi2Var.x(0)) {
                C(63);
            }
            ((xi2) this.c).z(0);
        }
        return z;
    }

    @Override // me2
    public final void dismiss() {
    }

    public /* synthetic */ xi2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public xi2(md3 md3Var, long j) {
        this.a = (byte) 7;
        this.c = md3Var;
        p5f.f(md3Var.d >= j);
        this.b = j;
    }

    public /* synthetic */ xi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
