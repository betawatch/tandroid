// default package

import android.graphics.RectF;
import android.location.Location;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wuf implements mv2, ir9, xnc, r95, ao0, s95, yyb, ly3, v07, vf4, xf2, tca, v78, co1 {
    public static wuf J;
    public static wuf b;
    public final /* synthetic */ byte a;
    public static final wuf c = new wuf(1);
    public static final wuf d = new wuf(2);
    public static final wuf e = new wuf(3);
    public static final /* synthetic */ wuf f = new wuf(4);
    public static final wuf h = new wuf(5);
    public static final wuf n = new wuf(6);
    public static final wuf r = new wuf(7);
    public static final wuf s = new wuf(8);
    public static final wuf w = new wuf(9);
    public static final wuf x = new wuf(10);
    public static final wuf y = new wuf(11);
    public static final wuf H = new wuf(12);
    public static final /* synthetic */ wuf I = new wuf(13);

    public /* synthetic */ wuf(byte b2) {
        this.a = b2;
    }

    public static String L1(uu5 uu5Var) {
        String str = uu5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) uu5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    public static synchronized void N1() {
        synchronized (wuf.class) {
            if (b == null) {
                b = new wuf((byte) 0);
            }
        }
    }

    public static String k1() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | j38.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    @Override // xf2
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // v07
    public final boolean B(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // ao0
    public final int B1() {
        return 0;
    }

    @Override // ly3
    public final int E0(ix4 ix4Var) {
        return ix4Var.x != null ? 1 : 0;
    }

    @Override // ao0
    public final int F0() {
        return 0;
    }

    @Override // xf2
    public final boolean G() {
        return false;
    }

    @Override // xf2
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // xf2
    public final cv8 H1() {
        return null;
    }

    @Override // xf2
    public final boolean I() {
        return false;
    }

    @Override // r95
    public final void J() {
        byte b2 = this.a;
    }

    @Override // ao0
    public final float J0() {
        return -1.0f;
    }

    @Override // xf2
    public final boolean J1(long j) {
        return false;
    }

    @Override // ao0
    public final float K0() {
        return -1.0f;
    }

    @Override // yyb
    public final azb M(ix4 ix4Var) {
        String str = ix4Var.t;
        List list = ix4Var.w;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new qv2(list);
                case "application/pgs":
                    return new qra((byte) 13);
                case "application/x-mp4-vtt":
                    return new up4((byte) 22);
                case "text/vtt":
                    return new s8b((byte) 9);
                case "application/x-quicktime-tx3g":
                    return new vsc(list);
                case "text/x-ssa":
                    return new j9b(list);
                case "application/vobsub":
                    return new qad(list);
                case "application/x-subrip":
                    return new myb();
                case "application/ttml+xml":
                    return new vrc();
            }
        }
        wo6.j(y50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // xf2
    public final int N() {
        return 0;
    }

    @Override // xf2
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override // xf2
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override // xf2
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // xf2
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override // xf2
    public final iy1 R() {
        return null;
    }

    @Override // xf2
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override // r95
    public final void U0() {
        byte b2 = this.a;
    }

    @Override // xf2
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override // yyb
    public final int W0(ix4 ix4Var) {
        String str = ix4Var.t;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        wo6.j(y50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // xf2
    public final boolean X() {
        return false;
    }

    @Override // xf2
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override // co1
    public final boolean Y0(fo1 fo1Var, float f2, float f3) {
        return false;
    }

    @Override // r95
    public final void Z(u95 u95Var) {
        byte b2 = this.a;
    }

    @Override // co1
    public final long a() {
        return 0L;
    }

    @Override // ir9
    public final void accept(Object obj, Object obj2) {
        ige igeVar = (ige) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        sc6 sc6Var = new sc6(Long.MAX_VALUE, 0, false, null, null);
        lff lffVar = igeVar.B;
        pg4 pg4Var = null;
        pg4[] pg4VarArr = lffVar == null ? null : lffVar.b;
        if (pg4VarArr != null) {
            int length = pg4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                pg4 pg4Var2 = pg4VarArr[i];
                if ("get_last_location_with_request".equals(pg4Var2.a)) {
                    pg4Var = pg4Var2;
                    break;
                }
                i++;
            }
            if (pg4Var != null && pg4Var.b() >= 1) {
                mvf mvfVar = (mvf) igeVar.k();
                yce yceVar = new yce(taskCompletionSource, (byte) 0);
                Parcel R = mvfVar.R();
                int i2 = i9e.a;
                R.writeInt(1);
                sc6Var.writeToParcel(R, 0);
                i9e.c(R, yceVar);
                mvfVar.V(R, 82);
                return;
            }
        }
        mvf mvfVar2 = (mvf) igeVar.k();
        Parcel R2 = mvfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                mvfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) i9e.a(obtain, Location.CREATOR);
                obtain.recycle();
                taskCompletionSource.setResult(location);
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            R2.recycle();
            throw th;
        }
    }

    @Override // xnc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // xf2
    public final boolean b() {
        return false;
    }

    @Override // xf2
    public final boolean b0() {
        return false;
    }

    @Override // v07
    public final boolean b1() {
        return false;
    }

    @Override // co1
    public final long c() {
        return 0L;
    }

    @Override // v07
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // xf2
    public final boolean e1() {
        return false;
    }

    @Override // xf2
    public final boolean e2(int i) {
        return false;
    }

    @Override // xf2
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // v78
    public final iha f0() {
        return new kf0(-9223372036854775807L);
    }

    @Override // xf2
    public final /* synthetic */ boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override // xf2
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    @Override // ly3
    public final fy3 g(iy3 iy3Var, ix4 ix4Var) {
        if (ix4Var.x == null) {
            return null;
        }
        return new vb4(new ey3(6001, new qvc()));
    }

    @Override // xf2
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override // ly3
    public final ky3 h(iy3 iy3Var, ix4 ix4Var) {
        return ky3.t;
    }

    @Override // xf2
    public final n6c h2() {
        return null;
    }

    @Override // ao0
    public final int i() {
        return 0;
    }

    @Override // xf2
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    public final pnf i1(ix4 ix4Var) {
        byte b2;
        byte b3;
        String str = ix4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new st(b3);
                case "application/x-icy":
                    return new cy5();
                case "application/id3":
                    return new hy5(null);
                case "application/x-emsg":
                    return new st(b2);
                case "application/x-scte35":
                    return new n8b();
            }
        }
        wo6.j(y50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // ao0
    public final int k0() {
        return 0;
    }

    @Override // ao0
    public final float l1() {
        return 0.0f;
    }

    @Override // xf2
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // ao0
    public final int m1() {
        return 0;
    }

    @Override // vf4
    public final vmc n1(int i, int i2) {
        return new lv3();
    }

    @Override // xf2
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // xf2
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override // xf2
    public final String s(long j) {
        return null;
    }

    @Override // xf2
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override // yyb
    public final boolean t(ix4 ix4Var) {
        switch (this.a) {
            case 2:
                String str = ix4Var.t;
                if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
                    break;
                }
                break;
            default:
                String str2 = ix4Var.t;
                if (!Objects.equals(str2, "text/x-ssa") && !Objects.equals(str2, "text/vtt") && !Objects.equals(str2, "application/x-mp4-vtt") && !Objects.equals(str2, "application/x-subrip") && !Objects.equals(str2, "application/x-quicktime-tx3g") && !Objects.equals(str2, "application/pgs") && !Objects.equals(str2, "application/vobsub") && !Objects.equals(str2, "application/dvbsubs") && !Objects.equals(str2, "application/ttml+xml")) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // xf2
    public final int t0() {
        return 0;
    }

    @Override // xf2
    public final boolean t1() {
        return false;
    }

    @Override // v78
    public final long u(xg3 xg3Var) {
        return -1L;
    }

    @Override // v07
    public final boolean v0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        Object g = rq2Var.g(new ei9(ig0.class, Executor.class));
        g.getClass();
        return new rc4((Executor) g);
    }

    @Override // v07
    public final int w0() {
        return MediaCodecList.getCodecCount();
    }

    @Override // co1
    public final e x() {
        return null;
    }

    @Override // xf2
    public final boolean x0(long j) {
        return false;
    }

    @Override // ao0
    public final int y0() {
        return 0;
    }

    @Override // xf2
    public final boolean y1(co coVar) {
        return false;
    }

    private final void F1() {
    }

    private final void K1() {
    }

    private final void v1() {
    }

    private final void w1() {
    }

    @Override // xf2
    public final void R0() {
    }

    @Override // vf4
    public final void a0() {
    }

    @Override // xf2
    public final void a2() {
    }

    @Override // ly3
    public final void d() {
    }

    @Override // xf2
    public final void g2() {
    }

    @Override // xf2
    public final void j() {
    }

    @Override // s95
    public final void m() {
    }

    @Override // xf2
    public final void o0() {
    }

    @Override // xf2
    public final void q() {
    }

    @Override // ly3
    public final void release() {
    }

    @Override // xf2
    public final void x1() {
    }

    private final void D1(u95 u95Var) {
    }

    private final void z1(u95 u95Var) {
    }

    @Override // vf4
    public final void A1(iha ihaVar) {
    }

    @Override // co1
    public final void B0(fo1 fo1Var) {
    }

    @Override // co1
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // xf2
    public final void C0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void E(eg2 eg2Var) {
    }

    @Override // xf2
    public final void E1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void G1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void L0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void M1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void O(eg2 eg2Var) {
    }

    @Override // xf2
    public final void P0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void Q(eg2 eg2Var) {
    }

    @Override // xf2
    public final void S(fi7 fi7Var) {
    }

    @Override // xf2
    public final void S0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void V0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void W(int i) {
    }

    @Override // xf2
    public final void X0(eg2 eg2Var) {
    }

    @Override // v78
    public final void a1(long j) {
    }

    @Override // xf2
    public final void b2(eg2 eg2Var) {
    }

    @Override // xf2
    public final void c0(fi7 fi7Var) {
    }

    @Override // xf2
    public final void d0(String str) {
    }

    @Override // xf2
    public final void d1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void g0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void i2(eg2 eg2Var) {
    }

    @Override // xf2
    public final void j1(ci7 ci7Var) {
    }

    @Override // xf2
    public final void k(eg2 eg2Var) {
    }

    @Override // co1
    public final void l(fo1 fo1Var) {
    }

    @Override // co1
    public final void q0(long j) {
    }

    @Override // co1
    public final void r(fo1 fo1Var) {
    }

    @Override // xf2
    public final void s1(eg2 eg2Var) {
    }

    @Override // co1
    public final void u0(fo1 fo1Var) {
    }

    @Override // xf2
    public final void z(eg2 eg2Var) {
    }

    @Override // co1
    public final void z0(fo1 fo1Var) {
    }

    @Override // xf2
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override // s95
    public final void H0(u95 u95Var, long j) {
    }

    @Override // xf2
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // xf2
    public final void I1(String str, String str2) {
    }

    @Override // co1
    public final void L(fo1 fo1Var, int i) {
    }

    @Override // xf2
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // xf2
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // xf2
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override // xf2
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override // ly3
    public final void h0(Looper looper, jx8 jx8Var) {
    }

    @Override // xf2
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override // xf2
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // co1
    public final void n(fo1 fo1Var, String str) {
    }

    @Override // xf2
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override // xf2
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override // xf2
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override // xf2
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override // xf2
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // co1
    public final void D0(zd2 zd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // xf2
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // xf2
    public final void M0(eg2 eg2Var, float f2, float f3) {
    }

    @Override // co1
    public final void N0(fo1 fo1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // xf2
    public final void Z1(eg2 eg2Var, float f2, float f3) {
    }

    @Override // xf2
    public final void c1(eg2 eg2Var, float f2, float f3) {
    }

    @Override // xf2
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override // xf2
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override // co1
    public final void p(fo1 fo1Var, int i, int i2) {
    }

    @Override // xf2
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override // xf2
    public final void v(eg2 eg2Var, float f2, float f3) {
    }

    @Override // xf2
    public final void V(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // xf2
    public final void n0(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    @Override // xf2
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // tca
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // tca
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // xf2
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // xf2
    public final void F(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // co1
    public final void K(fo1 fo1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // xf2
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // xf2
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // xf2
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // xf2
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
