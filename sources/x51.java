// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x51 implements wjc, td, c03, ceb, pc6, ch7, d47, ov2, OnSuccessListener, fxa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x51(hm8 hm8Var, int i) {
        this.a = (byte) 5;
        this.c = hm8Var;
        this.b = i;
    }

    @Override // ov2
    public final void accept(Object obj) {
        ((in8) obj).i0((t00) this.c, this.b);
    }

    @Override // ch7
    public final boolean b(TLRPC.TL_error tL_error) {
        v06 v06Var = (v06) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            v06Var.setOnDismissListener(new r06(v06Var, this.b, b));
        }
        v06Var.dismiss();
        return false;
    }

    @Override // wjc
    public final void d(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                y51 y51Var = (y51) obj;
                ArrayList arrayList2 = y51Var.k;
                ArrayList arrayList3 = y51Var.j;
                if (z) {
                    y51Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    y51Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                y51Var.e.run();
                break;
            default:
                vi4 vi4Var = (vi4) obj;
                LongSparseIntArray longSparseIntArray = vi4Var.I;
                vi4Var.E = i;
                if (z) {
                    vi4Var.u0(vi4Var.G, arrayList, true);
                    vi4Var.G = arrayList;
                    for (int i3 = 0; i3 < vi4Var.G.size(); i3++) {
                        vi4Var.H.remove(vi4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!ai3.B(keyAt) && !vi4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    vi4Var.u0(vi4Var.H, arrayList, false);
                    vi4Var.H = arrayList;
                    for (int i6 = 0; i6 < vi4Var.H.size(); i6++) {
                        Long l = (Long) vi4Var.H.get(i6);
                        vi4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                vi4Var.m0();
                vi4Var.l0(false);
                vi4Var.C0();
                break;
        }
    }

    @Override // fxa
    public final void e(axa axaVar, float f, float f2) {
        hxa hxaVar = (hxa) this.c;
        if (hxaVar.d || hxaVar.e || hxaVar.f || !this.b) {
            return;
        }
        hxaVar.c(f, f2);
    }

    @Override // ceb
    public final void h(boolean z) {
        ti3 ti3Var = (ti3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = ti3Var.b == 1;
        vdb vdbVar = ti3Var.s;
        if (z2) {
            if (!vdbVar.z) {
                return;
            }
        } else if (!vdbVar.p) {
            return;
        }
        vdbVar.S(z2);
    }

    @Override // c03
    public final void i(long j) {
        zn znVar = ((wd2) this.c).a.B3;
        if (znVar != null) {
            znVar.t(fg6.M((int) j, this.b), true, true);
        }
    }

    @Override // pc6
    public final void invoke(Object obj) {
        ((vm8) obj).D(((hm8) this.c).a, this.b ? 1 : 0);
    }

    @Override // d47
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        long k;
        int i2;
        byte b = this.a;
        long j = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                try {
                    ig9 u = ys5.u(tx6.a(l17Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        m27Var.t();
                        int l0 = m27Var.t.l0();
                        m27Var.t();
                        k = m27Var.t.k();
                        i2 = l0;
                    }
                    return m27Var.o(l17Var, u, i2, k);
                } catch (RuntimeException e) {
                    vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return yve.b(e);
                }
            default:
                try {
                    ys5 a = j41.a((IBinder) obj);
                    vs5 p = ys5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(tx6.a(l17Var.c, bundle));
                    }
                    ig9 f = p.f();
                    if (!z) {
                        m27Var.t();
                        i3 = m27Var.t.l0();
                        m27Var.t();
                        j = m27Var.t.k();
                    }
                    return m27Var.o(l17Var, f, i3, j);
                } catch (RuntimeException e2) {
                    vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return yve.b(e2);
                }
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = m5f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((d81) obj).r0(z);
                break;
            case 2:
                gw1 gw1Var = (gw1) obj;
                ts1 ts1Var = gw1Var.a0;
                if (ts1Var != null) {
                    if (!z) {
                        ts1Var.G();
                        break;
                    } else {
                        gw1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                td5 td5Var = ((uc5) obj).b;
                td5Var.P2.C(0, null);
                td5Var.X0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                hy9 hy9Var = (hy9) obj;
                hy9Var.c.C(0, null);
                hy9Var.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    public /* synthetic */ x51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
