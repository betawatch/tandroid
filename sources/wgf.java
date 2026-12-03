// default package

import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wgf implements js2, mta, v8c, k61, ks2, w6a, kha, m40, e93, sq6, ga4, fd2, yz9, iw7, bm1 {
    public static wgf F;
    public static wgf b;
    public final /* synthetic */ byte a;
    public static final wgf c = new wgf(1);
    public static final wgf d = new wgf(2);
    public static final /* synthetic */ wgf e = new wgf(3);
    public static final /* synthetic */ wgf f = new wgf(4);
    public static final wgf h = new wgf(5);
    public static final wgf n = new wgf(6);
    public static final wgf r = new wgf(7);
    public static final /* synthetic */ wgf s = new wgf(8);
    public static final wgf w = new wgf(9);
    public static final wgf x = new wgf(10);
    public static final wgf y = new wgf(11);
    public static final wgf E = new wgf(12);

    public /* synthetic */ wgf(byte b2) {
        this.a = b2;
    }

    public static String B0(dm5 dm5Var) {
        String str = dm5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) dm5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    public static synchronized void D0() {
        synchronized (wgf.class) {
            if (b == null) {
                b = new wgf((byte) 0);
            }
        }
    }

    public static String x0() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | ds7.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static tga z0(qaf qafVar) {
        boolean z = false;
        return new tga(System.currentTimeMillis() + 3600000, new d40(8), new h10(true, z, z), 10.0d, 1.2d, 60);
    }

    @Override // fd2
    public final boolean A1(om omVar) {
        return false;
    }

    @Override // iw7
    public final j4a D() {
        return new nd0(-9223372036854775807L);
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // fd2
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fd2
    public final hj8 J1() {
        return null;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean M() {
        return false;
    }

    @Override // fd2
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int N() {
        return 0;
    }

    @Override // fd2
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sq6
    public final boolean R(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // fd2
    public final boolean R1(s87 s87Var) {
        return true;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // sq6
    public final int V() {
        return MediaCodecList.getCodecCount();
    }

    @Override // fd2
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 1:
                Object j = rn2Var.j(new s59(ll0.class, Executor.class));
                j.getClass();
                return new q74((Executor) j);
            case 2:
            default:
                return new tyd((s4e) rn2Var.b(s4e.class), (r74) rn2Var.b(r74.class));
            case 3:
                return new t4e((ok7) rn2Var.b(ok7.class));
        }
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    @Override // bm1
    public final long a() {
        return 0L;
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // v8c
    public final Object apply(Object obj) {
        gff gffVar = (gff) obj;
        try {
            int i = gffVar.i();
            byte[] bArr = new byte[i];
            opf opfVar = new opf(i, bArr);
            asf a = xrf.c.a(gff.class);
            gxd gxdVar = opfVar.a;
            if (gxdVar == null) {
                gxdVar = new gxd();
                Charset charset = lqf.a;
                gxdVar.a = opfVar;
                opfVar.a = gxdVar;
            }
            a.g(gffVar, gxdVar);
            if (i - opfVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            qkc.f(ig4.y("Serializing ", gffVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // fd2
    public final boolean b() {
        return false;
    }

    @Override // bm1
    public final long c() {
        return 0L;
    }

    @Override // fd2
    public final boolean c0() {
        return false;
    }

    @Override // e93
    public final g93 createDataSource() {
        return new od4(false);
    }

    @Override // sq6
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // ga4
    public final u7c e0(int i, int i2) {
        return new qq3();
    }

    @Override // ks2
    public final List f(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (vr2 vr2Var : componentRegistrar.getComponents()) {
            String str = vr2Var.a;
            if (str != null) {
                e92 e92Var = new e92((Object) str, (Object) vr2Var, (byte) 9);
                Set set = vr2Var.b;
                Set set2 = vr2Var.c;
                byte b2 = vr2Var.d;
                boolean z = vr2Var.e;
                vr2Var = new vr2(str, set, set2, b2, z ? 1 : 0, e92Var, vr2Var.g);
            }
            arrayList.add(vr2Var);
        }
        return arrayList;
    }

    @Override // fd2
    public final boolean g() {
        byte b2 = this.a;
        return true;
    }

    @Override // bm1
    public final boolean i0(em1 em1Var, float f2, float f3) {
        return false;
    }

    @Override // fd2
    public final boolean i1() {
        return false;
    }

    @Override // fd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // k61
    public final byte[] j(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // fd2
    public final /* synthetic */ boolean j1(s87 s87Var) {
        return cq1.a(s87Var);
    }

    @Override // fd2
    public final boolean j2(ld2 ld2Var, s87 s87Var) {
        return false;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final boolean k1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final zrb l2() {
        return null;
    }

    @Override // iw7
    public final long o(bd3 bd3Var) {
        return -1L;
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // m40
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            nf6.i("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            nf6.i(cn9.k(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
            return;
        }
        int remaining = shortBuffer.remaining() / i3;
        int ceil = (int) Math.ceil((i2 / i) * remaining);
        int i4 = remaining - ceil;
        float f2 = ceil;
        float f3 = f2 / f2;
        float f4 = i4;
        float f5 = f4 / f4;
        while (ceil > 0 && i4 > 0) {
            if (f3 >= f5) {
                shortBuffer2.put(shortBuffer.get());
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer.get());
                }
                ceil--;
                f3 = ceil / f2;
            } else {
                shortBuffer.position(shortBuffer.position() + i3);
                i4--;
                f5 = i4 / f4;
            }
        }
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sq6
    public final boolean t(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // kha
    public final tga t0(qaf qafVar, JSONObject jSONObject) {
        return z0(qafVar);
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override // fd2
    public final String u(long j) {
        return null;
    }

    @Override // fd2
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override // sq6
    public final boolean v0() {
        return false;
    }

    @Override // bm1
    public final e w() {
        return null;
    }

    @Override // fd2
    public final boolean w0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean w1() {
        return false;
    }

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // ga4
    public final void B() {
    }

    @Override // fd2
    public final void Q0() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void d2() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // fd2
    public final void k2() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // fd2
    public final void z1() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void C0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var) {
    }

    @Override // bm1
    public final void I(long j) {
    }

    @Override // fd2
    public final void I1(ld2 ld2Var) {
    }

    @Override // bm1
    public final void J(em1 em1Var) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Q(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(s87 s87Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // bm1
    public final void b0(em1 em1Var) {
    }

    @Override // fd2
    public final void d0(s87 s87Var) {
    }

    @Override // fd2
    public final void e2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void h1(ld2 ld2Var) {
    }

    @Override // bm1
    public final void i(em1 em1Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // ga4
    public final void m0(j4a j4aVar) {
    }

    @Override // fd2
    public final void m2(ld2 ld2Var) {
    }

    @Override // bm1
    public final void n(em1 em1Var) {
    }

    @Override // fd2
    public final void n1(p87 p87Var) {
    }

    @Override // iw7
    public final void p0(long j) {
    }

    @Override // fd2
    public final void v1(ld2 ld2Var) {
    }

    @Override // bm1
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // fd2
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override // bm1
    public final void C(em1 em1Var, int i) {
    }

    @Override // fd2
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void K1(String str, String str2) {
    }

    @Override // fd2
    public final void M1(ld2 ld2Var, q88 q88Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // bm1
    public final void k(em1 em1Var, String str) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void q1(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void a2(ld2 ld2Var, float f2, float f3) {
    }

    @Override // bm1
    public final void f0(em1 em1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // fd2
    public final void f1(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // bm1
    public final void m(em1 em1Var, int i, int i2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // bm1
    public final void q(em1 em1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void v(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // yz9
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // yz9
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // bm1
    public final void y(em1 em1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // fd2
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void t1(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
