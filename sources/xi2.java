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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xi2 implements q83, le2, dx9, ma4, na4, OnFailureListener {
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

    public final void A() {
        this.b = 0L;
        xi2 xi2Var = (xi2) this.c;
        if (xi2Var != null) {
            xi2Var.A();
        }
    }

    @Override // na4
    public final void B() {
        ((na4) this.c).B();
    }

    public final void C(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            v();
            ((xi2) this.c).C(i - 64);
        }
    }

    @Override // q83
    public final long D(long j, long j2) {
        qj2 qj2Var = (qj2) this.c;
        return nkc.f(qj2Var.e, j + this.b, true);
    }

    @Override // q83
    public final boolean J() {
        return true;
    }

    @Override // q83
    public final long P() {
        return 0L;
    }

    @Override // na4
    public final void Q0(q6a q6aVar) {
        ((na4) this.c).Q0(new l8b(this, q6aVar, q6aVar));
    }

    @Override // q83
    public final long S(long j) {
        return ((qj2) this.c).a;
    }

    @Override // q83
    public final long U(long j, long j2) {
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

    @Override // ma4
    public final void b(int i, int i2, byte[] bArr) {
        ((kd3) this.c).d(bArr, i, i2, false);
    }

    @Override // ma4
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((kd3) this.c).c(bArr, 0, i2, z);
    }

    @Override // ma4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((kd3) this.c).d(bArr, i, i2, z);
    }

    @Override // q83
    public final long e(long j) {
        return ((qj2) this.c).e[(int) j] - this.b;
    }

    @Override // ma4
    public final long f() {
        return ((kd3) this.c).f() - this.b;
    }

    @Override // ma4
    public final void g(int i) {
        ((kd3) this.c).a(i, false);
    }

    @Override // ma4
    public final long getLength() {
        return ((kd3) this.c).c - this.b;
    }

    @Override // ma4
    public final long getPosition() {
        return ((kd3) this.c).d - this.b;
    }

    @Override // le2
    public final void h() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        f8c f8cVar = new f8c(bundle);
        f8cVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        f8cVar.e = profileActivity.n5;
        profileActivity.presentFragment(f8cVar);
    }

    @Override // ma4
    public final void i() {
        ((kd3) this.c).f = 0;
    }

    @Override // q83
    public final long j(long j, long j2) {
        return ((qj2) this.c).d[(int) j];
    }

    @Override // dx9
    public final void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((pv9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // q83
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override // le2
    public final void m() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            m41.A(profileActivity, z, null).j();
        }
        profileActivity.a4();
        profileActivity.m4(true);
    }

    @Override // le2
    public final void n() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = xz6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new z29(k, profileActivity.A0));
        }
    }

    @Override // q83
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // na4
    public final dac o0(int i, int i2) {
        return ((na4) this.c).o0(i, i2);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 9:
                int statusCode = exc instanceof ap ? ((ap) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((ph9) ((op9) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((mnd) it.next()).b(j, statusCode, null);
                }
                break;
            case 10:
                ((obf) this.c).b.set(this.b);
                break;
            case 11:
                ((obf) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((qec) this.c).c).set(this.b);
                break;
        }
    }

    @Override // ma4
    public final void p(int i) {
        ((kd3) this.c).l(i, false);
    }

    @Override // le2
    public final void q() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = li7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(pw7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + pw7.p(j, profileActivity.g1, false), z2).apply();
        if (m41.a(profileActivity)) {
            m41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override // q83
    public final la9 r(long j) {
        return new la9(((qj2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // g93
    public final int read(byte[] bArr, int i, int i2) {
        return ((kd3) this.c).read(bArr, i, i2);
    }

    @Override // ma4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((kd3) this.c).c(bArr, i, i2, false);
    }

    @Override // le2
    public final void s(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                m();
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
        profileActivity.a4();
        profileActivity.m4(true);
    }

    @Override // dx9
    public final void t(MediaFormat mediaFormat) {
        ((pv9) this.c).n(mediaFormat, true);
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

    public final int u(int i) {
        xi2 xi2Var = (xi2) this.c;
        if (xi2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + xi2Var.u(i - 64);
    }

    public final void v() {
        if (((xi2) this.c) == null) {
            this.c = new xi2((byte) 0);
        }
    }

    public final void w(up7 up7Var) {
        this.b++;
        Thread thread = new Thread(up7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(up7Var);
        thread.start();
    }

    public final boolean x(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        v();
        return ((xi2) this.c).x(i - 64);
    }

    public final void y(int i, boolean z) {
        if (i >= 64) {
            v();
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
            v();
            ((xi2) this.c).y(0, z2);
        }
    }

    public final boolean z(int i) {
        if (i >= 64) {
            v();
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

    @Override // le2
    public final void dismiss() {
    }

    public /* synthetic */ xi2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public xi2(kd3 kd3Var, long j) {
        this.a = (byte) 7;
        this.c = kd3Var;
        g5f.f(kd3Var.d >= j);
        this.b = j;
    }

    public /* synthetic */ xi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
