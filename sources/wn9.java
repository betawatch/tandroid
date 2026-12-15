// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn9 implements ww3, jo9, anc, im3, vd, r7a, xu9, lh0, wm0, au5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, wf9, yz7, vj9, vf9, lgb, aj2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wn9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // im3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // aj2
    public final void a() {
        zna znaVar = (zna) this.b;
        float progress = 1.0f - (znaVar.d.getProgress() * 0.143f);
        mf0 mf0Var = znaVar.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        znaVar.invalidate();
    }

    public final void b(int i) {
        xn9 xn9Var = (xn9) this.b;
        xn9Var.c = i;
        xn9Var.e(i);
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                a5a a5aVar = (a5a) obj;
                wy0 wy0Var = a5aVar.c;
                db7 E = wy0Var.E(i);
                a5a a5aVar2 = (a5a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!a5aVar.J.u()) {
                    a5aVar.J.h();
                    wy0Var.m(0, a5aVar2.r);
                }
                if (a5aVar.J.u()) {
                    a5aVar.J.i(E, view, 0);
                    if (!a5aVar.J.u()) {
                        wy0Var.m(0, a5aVar2.r);
                    }
                    rk4 rk4Var = a5aVar.K;
                    int f1 = E.f1();
                    rk4Var.a = db7.B0(E.k);
                    rk4Var.b = f1;
                }
                return true;
            default:
                return ((lba) obj).U0(i, view);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // jo9
    public final v06 d(bp9 bp9Var) {
        return v06.K((wp9) ((nx8) this.b).b, bp9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // ww3
    public final void e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                oo9 oo9Var = (oo9) obj;
                bp9 bp9Var = oo9Var.d;
                wl0 wl0Var = oo9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = bp9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = lv9.f(bp9Var.getText());
                    }
                }
                vq9 vq9Var = oo9Var.h;
                if (vq9Var != null && oo9Var.f != null) {
                    vq9Var.a.d4();
                    break;
                }
                break;
            case 7:
                ((ou9) obj).g();
                break;
            default:
                wu9 wu9Var = (wu9) obj;
                wl0 wl0Var2 = wu9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = wu9Var.r.r2;
                }
                wu9Var.w();
                uq9 uq9Var = wu9Var.F;
                if (uq9Var != null && wu9Var.a != null) {
                    uq9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // r7a
    public final void f(float f) {
        db7 db7Var = ((at9) this.b).Z;
        if (db7Var == null) {
            return;
        }
        db7Var.b0 = f;
        MediaController.y().f0(db7Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0120  */
    @Override // vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        long j;
        uba ubaVar = (uba) this.b;
        LinkedHashMap linkedHashMap = ubaVar.c2;
        tba tbaVar = ubaVar.P1;
        HashSet hashSet = ubaVar.V1;
        byte b = 3;
        if (view instanceof avb) {
            linkedHashMap.clear();
            ubaVar.Y0(true);
        } else if (view instanceof fca) {
            fca fcaVar = (fca) view;
            TLRPC.User user = fcaVar.getUser();
            TLRPC.Chat chat = fcaVar.getChat();
            long j2 = user != null ? user.id : -chat.id;
            if (hashSet.contains(Long.valueOf(j2))) {
                hashSet.remove(Long.valueOf(j2));
            } else {
                hashSet.add(Long.valueOf(j2));
                Long valueOf = Long.valueOf(j2);
                if (user == null) {
                    user = chat;
                }
                linkedHashMap.put(valueOf, user);
            }
            if (hashSet.size() != 11 || ubaVar.i2 != 1) {
                j = 1;
                if (hashSet.size() != xo0.g() + 1 || ubaVar.i2 != 2) {
                    tbaVar.b(true, hashSet, new pba(ubaVar, (byte) 1), null);
                    ubaVar.d1(true, false);
                    if (chat != null && !bf2.t0(chat) && hashSet.contains(Long.valueOf(j2))) {
                        Context context = ubaVar.n1.getContext();
                        cyb cybVar = ubaVar.H0;
                        hu huVar = new hu((Object) ubaVar, j2, (byte) 29);
                        pba pbaVar = new pba(ubaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
                        boolean V = bf2.V(chat);
                        String M0 = ki6.M0(V ? 2131753384 : 2131753382, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = ki6.M0(V ? 2131753383 : 2131753381, null);
                        alertDialog$Builder.j(ki6.M0(2131754479, "Add"), new o(atomicBoolean, pbaVar, (byte) 19));
                        alertDialog$Builder.g(ki6.M0(2131752564, "Cancel"), new mja(b));
                        alertDialog$Builder.i(new bg(atomicBoolean, huVar, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        ubaVar.T0();
                    }
                    if (view instanceof wba) {
                        return;
                    }
                    long hashCode = ((wba) view).getCountry().default_name.hashCode();
                    if (hashSet.contains(Long.valueOf(hashCode))) {
                        hashSet.remove(Long.valueOf(hashCode));
                    } else {
                        hashSet.add(Long.valueOf(hashCode));
                    }
                    if (hashSet.size() == xo0.i() + j && ubaVar.i2 == 3) {
                        hashSet.remove(Long.valueOf(hashCode));
                        ubaVar.a1();
                        return;
                    }
                    tbaVar.b(true, hashSet, new pba(ubaVar, (byte) 3), ubaVar.b2);
                    if (TextUtils.isEmpty(ubaVar.e2)) {
                        ubaVar.d1(true, false);
                        return;
                    }
                    ubaVar.e2 = null;
                    tbaVar.setText("");
                    ubaVar.d1(false, false);
                    ubaVar.d1(true, true);
                    return;
                }
            }
            hashSet.remove(Long.valueOf(j2));
            ubaVar.a1();
            return;
        }
        j = 1;
        if (view instanceof wba) {
        }
    }

    @Override // lgb
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                zca zcaVar = (zca) obj;
                if (zcaVar != null) {
                    zcaVar.c();
                    break;
                }
                break;
            default:
                xfb xfbVar = (xfb) obj;
                if (z) {
                    xfbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((mr9[]) this.b)[0] == null || !(view instanceof jv9)) {
            return;
        }
        ((jv9) view).A();
    }

    public final void k(Canvas canvas) {
        e0a e0aVar = (e0a) this.b;
        Paint paint = e0aVar.K;
        RectF rectF = e0aVar.d;
        e0aVar.d(canvas);
        f0a f0aVar = e0aVar.P;
        FrameLayout frameLayout = f0aVar.h;
        TextureView textureView = f0aVar.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - f0aVar.U) * bm.M(12.0f);
        rectF.set(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight());
        canvas.clipRect(rectF);
        paint.setColor(-16777216);
        canvas.drawRoundRect(rectF, M, M, paint);
        if (textureView.isAvailable() && textureView.isAttachedToWindow()) {
            canvas.translate(textureView.getLeft(), textureView.getTop());
            canvas.concat(textureView.getMatrix());
            textureView.draw(canvas);
        }
        canvas.restore();
    }

    @Override // wm0
    public final int m(cyb cybVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ((qi7) this.b).run();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (oj7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // im3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, dac dacVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                yr9 yr9Var = (yr9) obj;
                if (arrayList.isEmpty() || ((bm7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                yr9Var.run(((bm7) arrayList.get(0)).a);
                om3Var.finishFragment();
                return true;
            default:
                vl3 vl3Var = (vl3) obj;
                int i3 = vl3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = vl3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((db7) hashMap.get((rk4) it.next()));
                }
                hashMap.clear();
                vl3Var.R(false);
                if (arrayList.size() > 1 || ((bm7) arrayList.get(0)).a == ilc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((bm7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            tga.B(k5.a(i3).a).q0(rga.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        tga.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    om3Var.finishFragment();
                } else {
                    long j3 = ((bm7) arrayList.get(0)).a;
                    Bundle j4 = zu2.j("scrollToTopOnResume", true);
                    if (!si3.B(j3)) {
                        if (si3.D(j3)) {
                            j4.putLong("user_id", j3);
                        } else {
                            j4.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        j4.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    gw1 gw1Var = new gw1(j4);
                    om3Var.presentFragment(gw1Var, true);
                    gw1Var.bc(arrayList2);
                }
                return true;
        }
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        p7a p7aVar = (p7a) this.b;
        xw5 I0 = bm.I0(rddVar, false);
        p7aVar.setPadding(I0.a, I0.b, I0.c, I0.d);
        return rdd.b;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        h0a h0aVar = (h0a) this.b;
        if (!z || z2) {
            return;
        }
        h0aVar.a();
    }

    @Override // vj9
    public final void u(long j, v68 v68Var) {
        s6e.a(j, v68Var, ((p8a) this.b).c);
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    @Override // r7a
    public final void h(float f) {
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}
