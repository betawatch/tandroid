// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yn2 implements cqa, dv2, p5e, nkb, s41, hea, lme, of2, z50, v63, nn6 {
    public final /* synthetic */ byte a;
    public static final yn2 b = new yn2(1);
    public static final yn2 c = new yn2(2);
    public static final yn2 d = new yn2(3);
    public static final ara e = new ara(null, null, null, null, null);
    public static final /* synthetic */ yn2 f = new yn2(5);
    public static final yn2 h = new yn2(6);
    public static final yn2 n = new yn2(7);
    public static final yn2 r = new yn2(8);
    public static final yn2 s = new yn2(9);
    public static final /* synthetic */ yn2 w = new yn2(10);
    public static final yn2 x = new yn2(11);
    public static final yn2 y = new yn2(12);
    public static final /* synthetic */ yn2 H = new yn2(13);

    public /* synthetic */ yn2(byte b2) {
        this.a = b2;
    }

    public static byte[] t(r06 r06Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(r06Var.size());
        Iterator<E> it = r06Var.iterator();
        while (it.hasNext()) {
            e93 e93Var = (e93) it.next();
            Bundle a = e93Var.a();
            Bitmap bitmap = e93Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                v2h.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(e93.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static void v(zxf zxfVar, wk6 wk6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (zxfVar.G) {
            owf owfVar = (owf) zxfVar.G.remove(wk6Var);
            if (owfVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            hg4 hg4Var = null;
            owfVar.b.j().b = null;
            if (z) {
                cxg cxgVar = zxfVar.B;
                hg4[] hg4VarArr = cxgVar == null ? null : cxgVar.b;
                if (hg4VarArr != null) {
                    int length = hg4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        hg4 hg4Var2 = hg4VarArr[i];
                        if ("location_updates_with_callback".equals(hg4Var2.a)) {
                            hg4Var = hg4Var2;
                            break;
                        }
                        i++;
                    }
                    if (hg4Var != null && hg4Var.b() >= 1) {
                        edh edhVar = (edh) zxfVar.k();
                        luf lufVar = new luf(Boolean.TRUE, taskCompletionSource);
                        Parcel R = edhVar.R();
                        int i2 = arf.a;
                        R.writeInt(1);
                        int r2 = s4h.r(R, 20293);
                        s4h.q(R, 1, 4);
                        R.writeInt(2);
                        s4h.f(R, 3, owfVar);
                        s4h.s(R, r2);
                        arf.c(R, lufVar);
                        edhVar.V(R, 89);
                    }
                }
                edh edhVar2 = (edh) zxfVar.k();
                xuf xufVar = new xuf(taskCompletionSource);
                int i3 = owf.c;
                IInterface queryLocalInterface = owfVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface ohhVar = queryLocalInterface instanceof elh ? (elh) queryLocalInterface : new ohh(owfVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = xufVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface bsgVar = queryLocalInterface2 instanceof l2h ? (l2h) queryLocalInterface2 : new bsg(xufVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = edhVar2.R();
                int i4 = arf.a;
                R2.writeInt(1);
                int r3 = s4h.r(R2, 20293);
                s4h.q(R2, 1, 4);
                R2.writeInt(2);
                s4h.f(R2, 5, ohhVar.asBinder());
                s4h.f(R2, 6, bsgVar.asBinder());
                s4h.s(R2, r3);
                edhVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        return false;
    }

    @Override // of2
    public final boolean J() {
        return false;
    }

    @Override // of2
    public final yt8 J1() {
        return null;
    }

    @Override // of2
    public final boolean L() {
        return false;
    }

    @Override // of2
    public final boolean L1(long j) {
        return false;
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        return false;
    }

    @Override // of2
    public final int O() {
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return true;
    }

    @Override // of2
    public final ay1 T() {
        return null;
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        return false;
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final boolean Z() {
        return false;
    }

    @Override // nn6
    public final void a() {
        synchronized (vnf.a) {
            Object obj = vnf.b;
            synchronized (obj) {
                try {
                    if (vnf.c) {
                        return;
                    }
                    long b2 = vnf.b();
                    synchronized (obj) {
                        SystemClock.elapsedRealtime();
                        vnf.d = b2;
                        vnf.c = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        return null;
    }

    @Override // p5e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // of2
    public final boolean b() {
        return false;
    }

    @Override // cqa
    public final Object c() {
        return e;
    }

    @Override // of2
    public final boolean c0() {
        return false;
    }

    @Override // s41
    public final void d(t41 t41Var, d41 d41Var, lu0 lu0Var, g82 g82Var) {
        t41Var.setInOutOffset(t41Var.getMeasuredHeight());
        g82Var.accept(Float.valueOf(t41Var.getTranslationY()));
        a8b a8bVar = new a8b((Object) t41Var, t41.IN_OUT_OFFSET_Y, 0.0f);
        a8bVar.m.a(0.8f);
        a8bVar.m.b(400.0f);
        a8bVar.a(new r41(t41Var, lu0Var, (byte) 0));
        a8bVar.b(new q41(g82Var, t41Var, (byte) 1));
        a8bVar.h();
        d41Var.run();
    }

    @Override // nkb
    public final Exception e(Status status) {
        return bxf.a(status);
    }

    @Override // cqa
    public final void f(Object obj, mbe mbeVar) {
        byte[] bytes = h96.d.b(ara.Companion.serializer(), (ara) obj).getBytes(jn1.a);
        bytes.getClass();
        mbeVar.a.write(bytes);
    }

    @Override // cqa
    public final Object g(FileInputStream fileInputStream) {
        try {
            h96 h96Var = h96.d;
            String str = new String(k1g.b(fileInputStream), jn1.a);
            hoh hohVar = h96Var.b;
            return (ara) h96Var.a(ara.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new o23("Cannot parse session configs", e2);
        }
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        return false;
    }

    @Override // z50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override // of2
    public final boolean h1() {
        return false;
    }

    @Override // of2
    public final boolean i() {
        return true;
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        return false;
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        return false;
    }

    @Override // of2
    public final iod l2() {
        return null;
    }

    @Override // s41
    public final void m(t41 t41Var, d41 d41Var, e41 e41Var, ey eyVar) {
        a8b a8bVar = new a8b(t41Var, t41.IN_OUT_OFFSET_Y, t41Var.getHeight());
        a8bVar.m.a(0.8f);
        a8bVar.m.b(400.0f);
        a8bVar.a(new yy0(e41Var, (byte) 2));
        a8bVar.b(new q41(eyVar, t41Var, (byte) 0));
        a8bVar.h();
        d41Var.run();
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // lme
    public final ime o(Class cls, w63 w63Var) {
        w63Var.getClass();
        return new sn6();
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // lme
    public final /* synthetic */ ime s(rm2 rm2Var, w63 w63Var) {
        return uwb.a(this, rm2Var, w63Var);
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final String u(long j) {
        return null;
    }

    @Override // of2
    public final int u0() {
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        f31.u(vf2Var.getContext(), str);
    }

    @Override // of2
    public final boolean w1() {
        return false;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        switch (this.a) {
            case 5:
                return new uv7(iq2Var.G(tv7.class));
            default:
                return new tv7(iq2Var.c(sxf.class));
        }
    }

    @Override // of2
    public final boolean x0(long j) {
        return false;
    }

    @Override // of2
    public final void R0() {
    }

    @Override // of2
    public final void d2() {
    }

    @Override // hea
    public final void finish() {
    }

    @Override // of2
    public final void j() {
    }

    @Override // of2
    public final void k2() {
    }

    @Override // nn6
    public final void p() {
    }

    @Override // of2
    public final void p0() {
    }

    @Override // of2
    public final void r() {
    }

    @Override // of2
    public final void z1() {
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
    }

    @Override // hea
    public final void D(ul3 ul3Var) {
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
    }

    @Override // of2
    public final void Y(int i) {
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
    }

    @Override // of2
    public final void e0(String str) {
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
    }

    @Override // hea
    public final void l(float f2) {
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void K1(String str, String str2) {
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // z50
    public final int k(int i, int i2, int i3) {
        return i;
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // of2
    public final void o0(vf2 vf2Var, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
