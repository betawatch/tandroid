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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xff implements wr2, usa, d8c, y51, xr2, h6a, wga, z30, l83, zp6, m94, sc2, jz9, tv7, ol1 {
    public static xff F;
    public static xff b;
    public final /* synthetic */ byte a;
    public static final xff c = new xff(1);
    public static final xff d = new xff(2);
    public static final /* synthetic */ xff e = new xff(3);
    public static final /* synthetic */ xff f = new xff(4);
    public static final xff h = new xff(5);
    public static final xff n = new xff(6);
    public static final xff r = new xff(7);
    public static final /* synthetic */ xff s = new xff(8);
    public static final xff w = new xff(9);
    public static final xff x = new xff(10);
    public static final xff y = new xff(11);
    public static final xff E = new xff(12);

    public /* synthetic */ xff(byte b2) {
        this.a = b2;
    }

    public static synchronized void B0() {
        synchronized (xff.class) {
            if (b == null) {
                b = new xff((byte) 0);
            }
        }
    }

    public static String w0() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | or7.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static fga y0(r9f r9fVar) {
        boolean z = false;
        return new fga(System.currentTimeMillis() + 3600000, new q30(8), new u00(true, z, z), 10.0d, 1.2d, 60);
    }

    public static String z0(jl5 jl5Var) {
        String str = jl5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) jl5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    @Override // sc2
    public final boolean A0(long j) {
        return false;
    }

    @Override // tv7
    public final u3a D() {
        return new ad0(-9223372036854775807L);
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override // sc2
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean K() {
        return false;
    }

    @Override // zp6
    public final boolean L(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // sc2
    public final si8 M1() {
        return null;
    }

    @Override // sc2
    public final boolean N() {
        return false;
    }

    @Override // sc2
    public final int O() {
        return 0;
    }

    @Override // sc2
    public final boolean O1(long j) {
        return false;
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override // sc2
    public final xv1 S() {
        return null;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sc2
    public final boolean U1(z77 z77Var) {
        return true;
    }

    @Override // zp6
    public final int V() {
        return MediaCodecList.getCodecCount();
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = dn2Var.f(new c59(zk0.class, Executor.class));
                f2.getClass();
                return new v64((Executor) f2);
            case 2:
            default:
                return new uxd((t3e) dn2Var.a(t3e.class), (w64) dn2Var.a(w64.class));
            case 3:
                return new u3e((vj7) dn2Var.a(vj7.class));
        }
    }

    @Override // sc2
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override // sc2
    public final boolean Z() {
        return false;
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override // ol1
    public final long a() {
        return 0L;
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override // d8c
    public final Object apply(Object obj) {
        hef hefVar = (hef) obj;
        try {
            int i = hefVar.i();
            byte[] bArr = new byte[i];
            pof pofVar = new pof(i, bArr);
            brf a = yqf.c.a(hef.class);
            kge kgeVar = pofVar.a;
            if (kgeVar == null) {
                kgeVar = new kge();
                Charset charset = mpf.a;
                kgeVar.a = pofVar;
                pofVar.a = kgeVar;
            }
            a.g(hefVar, kgeVar);
            if (i - pofVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            nic.g(rw6.o("Serializing ", hefVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // sc2
    public final boolean b() {
        return false;
    }

    @Override // ol1
    public final long c() {
        return 0L;
    }

    @Override // m94
    public final c7c c0(int i, int i2) {
        return new vp3();
    }

    @Override // l83
    public final n83 createDataSource() {
        return new tc4(false);
    }

    @Override // sc2
    public final boolean d0() {
        return false;
    }

    @Override // zp6
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // xr2
    public final List f(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (ir2 ir2Var : componentRegistrar.getComponents()) {
            String str = ir2Var.a;
            if (str != null) {
                r82 r82Var = new r82((Object) str, (Object) ir2Var, (byte) 9);
                Set set = ir2Var.b;
                Set set2 = ir2Var.c;
                byte b2 = ir2Var.d;
                boolean z = ir2Var.e;
                ir2Var = new ir2(str, set, set2, b2, z ? 1 : 0, r82Var, ir2Var.g);
            }
            arrayList.add(ir2Var);
        }
        return arrayList;
    }

    @Override // sc2
    public final boolean g() {
        byte b2 = this.a;
        return true;
    }

    @Override // y51
    public final byte[] j(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // ol1
    public final boolean j0(rl1 rl1Var, float f2, float f3) {
        return false;
    }

    @Override // sc2
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        return false;
    }

    @Override // sc2
    public final /* synthetic */ boolean m1(z77 z77Var) {
        return pp1.a(z77Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        return false;
    }

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        return false;
    }

    @Override // tv7
    public final long p(ic3 ic3Var) {
        return -1L;
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sc2
    public final hrb p2() {
        return null;
    }

    @Override // wga
    public final fga q0(r9f r9fVar, JSONObject jSONObject) {
        return y0(r9fVar);
    }

    @Override // z30
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            te6.i("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            te6.i(nm9.j(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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

    @Override // sc2
    public final String t(long j) {
        return null;
    }

    @Override // sc2
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override // zp6
    public final boolean u0() {
        return false;
    }

    @Override // zp6
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // ol1
    public final e w() {
        return null;
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override // sc2
    public final boolean z1() {
        return false;
    }

    @Override // m94
    public final void B() {
    }

    @Override // sc2
    public final void C1() {
    }

    @Override // sc2
    public final void T0() {
    }

    @Override // sc2
    public final void d() {
    }

    @Override // sc2
    public final void g2() {
    }

    @Override // sc2
    public final void h() {
    }

    @Override // sc2
    public final void o2() {
    }

    @Override // sc2
    public final void q() {
    }

    @Override // sc2
    public final void s0() {
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
    }

    @Override // sc2
    public final void F0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
    }

    @Override // ol1
    public final void I(long j) {
    }

    @Override // ol1
    public final void J(rl1 rl1Var) {
    }

    @Override // sc2
    public final void J1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
    }

    @Override // sc2
    public final void T(z77 z77Var) {
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Y(int i) {
    }

    @Override // sc2
    public final void Z0(yc2 yc2Var) {
    }

    @Override // ol1
    public final void b0(rl1 rl1Var) {
    }

    @Override // sc2
    public final void e0(z77 z77Var) {
    }

    @Override // m94
    public final void f0(u3a u3aVar) {
    }

    @Override // sc2
    public final void h0(String str) {
    }

    @Override // ol1
    public final void i(rl1 rl1Var) {
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
    }

    @Override // tv7
    public final void n0(long j) {
    }

    @Override // ol1
    public final void o(rl1 rl1Var) {
    }

    @Override // sc2
    public final void q1(w77 w77Var) {
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
    }

    @Override // ol1
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override // ol1
    public final void C(rl1 rl1Var, int i) {
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void N1(String str, String str2) {
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, b88 b88Var) {
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override // ol1
    public final void k(rl1 rl1Var, String str) {
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void d2(yc2 yc2Var, float f2, float f3) {
    }

    @Override // ol1
    public final void g0(rl1 rl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // ol1
    public final void n(rl1 rl1Var, int i, int i2) {
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override // ol1
    public final void r(rl1 rl1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // jz9
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // jz9
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // sc2
    public final void r0(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sc2
    public final void H(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ol1
    public final void y(rl1 rl1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // sc2
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
