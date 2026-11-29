// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ vc8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0211, code lost:
    
        if (r4.startsWith("https://" + ye7.t1(r0.U).N2) == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0480  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        of8 of8Var;
        float f;
        float f2;
        int i;
        int i2;
        TLRPC.Message message;
        byte b = this.a;
        String str = null;
        float f3 = 0.0f;
        byte b2 = 2;
        final byte b3 = 0;
        final PhotoViewer photoViewer = this.b;
        final byte b4 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                float f4 = -photoViewer.D1.b.getStateOrientation();
                if (Math.abs(f4) > 180.0f) {
                    f4 = f4 < 0.0f ? f4 + 360.0f : -(360.0f - f4);
                }
                photoViewer.K(f4, photoViewer.D1.b.getStateMirror(), new hc8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer.f2 && !photoViewer.K0()) {
                    photoViewer.V1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                if (!photoViewer.K0() && (of8Var = photoViewer.d) != null && of8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.A2(!photoViewer.L, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.e9;
                photoViewer.Y0(true);
                photoViewer.u(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.e9;
                s67 s67Var = photoViewer.S4;
                if (s67Var == null || !s67Var.q4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    s67 s67Var2 = photoViewer.S4;
                    if (s67Var2 != null && s67Var2.q4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.S4.K1;
                        final f73 f73Var = new f73();
                        bw5 H = bw5.H(photoViewer.f0, f73Var, photoViewer.p0, true);
                        H.b0(0.0f, -hm.L(46.0f));
                        H.W(5);
                        s67 s67Var3 = photoViewer.S4;
                        byte b5 = 4;
                        if (s67Var3.W0 == null && s67Var3.X0 == null) {
                            String str2 = s67Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!aec.h(i3).p() && !ye7.t1(photoViewer.U).N3() && !photoViewer.S4.b1) {
                                H.b(R.drawable.msg_block2, nd6.M0(2131749045, null), new Runnable() { // from class: mc8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        f73 f73Var2 = f73Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.e9;
                                                if (!aec.h(i4).p()) {
                                                    new jn8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new d41(photoViewer2.f0, f73Var2).c(nd6.M0(2131754481, null)).j();
                                                    ye7.t1(i4).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof zv1) {
                                                        zv1 zv1Var = (zv1) eVar;
                                                        zv1Var.ab(photoViewer2.S4);
                                                        zv1Var.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.e9;
                                                if (!aec.h(i4).p()) {
                                                    new jn8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new d41(photoViewer2.f0, f73Var2).c(nd6.M0(2131754481, null)).j();
                                                    ye7.t1(i4).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof zv1) {
                                                        zv1 zv1Var2 = (zv1) eVar2;
                                                        zv1Var2.ab(photoViewer2.S4);
                                                        zv1Var2.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                H.b(R.drawable.msg_info, nd6.M0(2131754939, null), new h78(photoViewer, f73Var, (byte) 4), false);
                                if ((photoViewer.l4 instanceof zv1) && !ye7.t1(i3).N3()) {
                                    H.j();
                                    H.b(R.drawable.msg_cancel, nd6.M0(2131746015, null), new Runnable() { // from class: mc8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b4;
                                            f73 f73Var2 = f73Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b6) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (!aec.h(i4).p()) {
                                                        new jn8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d41(photoViewer2.f0, f73Var2).c(nd6.M0(2131754481, null)).j();
                                                        ye7.t1(i4).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof zv1) {
                                                            zv1 zv1Var = (zv1) eVar;
                                                            zv1Var.ab(photoViewer2.S4);
                                                            zv1Var.cb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (!aec.h(i4).p()) {
                                                        new jn8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d41(photoViewer2.f0, f73Var2).c(nd6.M0(2131754481, null)).j();
                                                        ye7.t1(i4).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof zv1) {
                                                            zv1 zv1Var2 = (zv1) eVar2;
                                                            zv1Var2.ab(photoViewer2.S4);
                                                            zv1Var2.cb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            if (H.y() > 0) {
                                H.a0();
                                break;
                            }
                        }
                        bw5 K = H.K();
                        a8 a8Var = new a8(0, f73Var, photoViewer.F, true, false);
                        a8Var.setItemHeight(44);
                        a8Var.j(nd6.M0(2131753717, null), R.drawable.msg_arrow_back, null);
                        a8Var.getTextView().setPadding(nd6.a0 ? 0 : hm.L(40.0f), 0, nd6.a0 ? hm.L(40.0f) : 0, 0);
                        a8Var.setOnClickListener(new qo1(H, b2));
                        K.q(a8Var, dve.o(-1, -2));
                        K.q(new j8(photoViewer.F, f73Var), dve.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        byte b6 = 6;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(hm.J0(str3, false), ye7.t1(photoViewer.U).N2)) {
                                TextView textView = new TextView(photoViewer.F);
                                asb.X(textView, brb.Xc, f73Var);
                                textView.setTextSize(1, 14.0f);
                                f2 = 10.0f;
                                textView.setPadding(hm.L(18.0f), hm.L(10.0f), hm.L(18.0f), hm.L(10.0f));
                                textView.setMaxWidth(hm.L(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(m11.x(parse, null, null, m11.a(parse.getHost()), null));
                                int i4 = brb.I5;
                                hg0 Y = brb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                wrb M = asb.M(i4);
                                textView.setBackground(Y);
                                asb.j(textView, Y, null, M, f73Var);
                                textView.setOnClickListener(new qx5(photoViewer, H, (byte) 20));
                                textView.setOnLongClickListener(new v0(photoViewer, f73Var, b5));
                                arrayList.add(textView);
                                if (photoViewer.S4.W0 != null) {
                                    TextView textView2 = new TextView(photoViewer.F);
                                    asb.X(textView2, brb.E8, f73Var);
                                    textView2.setTextSize(1, 14.0f);
                                    textView2.setPadding(hm.L(18.0f), hm.L(f2), hm.L(18.0f), hm.L(f2));
                                    textView2.setMaxWidth(hm.L(f));
                                    textView2.setText(photoViewer.S4.W0);
                                    int i5 = brb.I5;
                                    hg0 Y2 = brb.Y(photoViewer.y0(i5), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                    wrb M2 = asb.M(i5);
                                    textView2.setBackground(Y2);
                                    asb.j(textView2, Y2, null, M2, f73Var);
                                    textView2.setOnClickListener(new View.OnClickListener() { // from class: lc8
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            byte b7 = b3;
                                            f73 f73Var2 = f73Var;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b7) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (hm.g(photoViewer2.S4.W0)) {
                                                        new d41(o21.a(photoViewer2.F), f73Var2).i(nd6.M0(2131743815, null)).j();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (hm.g(photoViewer2.S4.X0)) {
                                                        new d41(o21.a(photoViewer2.F), f73Var2).i(nd6.M0(2131743815, null)).j();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    arrayList.add(textView2);
                                }
                                if (photoViewer.S4.X0 != null) {
                                    TextView textView3 = new TextView(photoViewer.F);
                                    asb.X(textView3, brb.E8, f73Var);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setPadding(hm.L(18.0f), hm.L(f2), hm.L(18.0f), hm.L(f2));
                                    textView3.setMaxWidth(hm.L(f));
                                    textView3.setText(photoViewer.S4.X0);
                                    int i6 = brb.I5;
                                    hg0 Y3 = brb.Y(photoViewer.y0(i6), 0, 6);
                                    wrb M3 = asb.M(i6);
                                    textView3.setBackground(Y3);
                                    asb.j(textView3, Y3, null, M3, f73Var);
                                    textView3.setOnClickListener(new View.OnClickListener() { // from class: lc8
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            byte b7 = b4;
                                            f73 f73Var2 = f73Var;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b7) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (hm.g(photoViewer2.S4.W0)) {
                                                        new d41(o21.a(photoViewer2.F), f73Var2).i(nd6.M0(2131743815, null)).j();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (hm.g(photoViewer2.S4.X0)) {
                                                        new d41(o21.a(photoViewer2.F), f73Var2).i(nd6.M0(2131743815, null)).j();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    arrayList.add(textView3);
                                }
                                for (i = 0; i < arrayList.size(); i++) {
                                    View view2 = (View) arrayList.get(i);
                                    if (i > 0) {
                                        FrameLayout frameLayout = new FrameLayout(photoViewer.F);
                                        asb.h(brb.d7, f73Var, frameLayout);
                                        i2 = -1;
                                        LinearLayout.LayoutParams o = dve.o(-1, 1);
                                        o.height = 1;
                                        K.q(frameLayout, o);
                                    } else {
                                        i2 = -1;
                                    }
                                    K.q(view2, dve.o(i2, -2));
                                }
                                H.b(R.drawable.msg_channel, nd6.M0(2131744873, null), new b20(H, K, b6), false);
                                if (!aec.h(i3).p()) {
                                    H.b(R.drawable.msg_block2, nd6.M0(2131749045, null), new Runnable() { // from class: mc8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b3;
                                            f73 f73Var2 = f73Var;
                                            int i42 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b62) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (!aec.h(i42).p()) {
                                                        new jn8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d41(photoViewer2.f0, f73Var2).c(nd6.M0(2131754481, null)).j();
                                                        ye7.t1(i42).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof zv1) {
                                                            zv1 zv1Var = (zv1) eVar;
                                                            zv1Var.ab(photoViewer2.S4);
                                                            zv1Var.cb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (!aec.h(i42).p()) {
                                                        new jn8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d41(photoViewer2.f0, f73Var2).c(nd6.M0(2131754481, null)).j();
                                                        ye7.t1(i42).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof zv1) {
                                                            zv1 zv1Var2 = (zv1) eVar2;
                                                            zv1Var2.ab(photoViewer2.S4);
                                                            zv1Var2.cb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    }, false);
                                }
                                if (photoViewer.S4.b1) {
                                }
                                if (H.y() > 0) {
                                }
                            }
                        } else {
                            f = 300.0f;
                        }
                        f2 = 10.0f;
                        if (photoViewer.S4.W0 != null) {
                        }
                        if (photoViewer.S4.X0 != null) {
                        }
                        while (i < arrayList.size()) {
                        }
                        H.b(R.drawable.msg_channel, nd6.M0(2131744873, null), new b20(H, K, b6), false);
                        if (!aec.h(i3).p()) {
                        }
                        if (photoViewer.S4.b1) {
                        }
                        if (H.y() > 0) {
                        }
                    }
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.e9;
                s67 s67Var4 = photoViewer.S4;
                if (s67Var4 != null && s67Var4.D2(true)) {
                    ki2 ki2Var = photoViewer.K0;
                    s67 s67Var5 = photoViewer.S4;
                    LinearLayout linearLayout = ki2Var.b;
                    if (s67Var5 != null && (message = s67Var5.k) != null && message.media != null && s67Var5.D2(true)) {
                        int i7 = s67Var5.K1;
                        TLRPC.MessageMedia messageMedia = s67Var5.k.media;
                        ArrayList X = mic.X(i7, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i8 = 0;
                        while (i8 < X.size()) {
                            jic jicVar = (jic) X.get(i8);
                            lic a = jicVar.a();
                            String concat = nd6.a0(str, str, 2131746146, Integer.valueOf(jicVar.b())).concat(jicVar.a ? " (" + nd6.M0(2131746145, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(hm.i0(a.g.size, false, false));
                                spannableStringBuilder.append(nd6.M0(2131746149, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                do2 do2Var = new do2(R.drawable.msg_mini_arrow_mediabold, 0);
                                do2Var.w = 90.0f;
                                float L = hm.L(1.0f);
                                do2Var.r = f3;
                                do2Var.s = L;
                                do2Var.H = 0.85f;
                                spannableString.setSpan(do2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(hm.i0(a.g.size, false, false));
                            }
                            a8 c = r7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(ki2Var, s67Var5, jicVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i8++;
                            str = null;
                            f3 = 0.0f;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                x20 x20Var = photoViewer.G;
                if (x20Var != null && x20Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.G.getActionBarMenuOnItemClick().b(2);
                    photoViewer.p0.U(null, null);
                    break;
                }
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.e9;
                Activity activity = photoViewer.E;
                if (activity != null) {
                    photoViewer.Z3 = false;
                    photoViewer.Y3 = (byte) 2;
                    if (photoViewer.X3 == -10) {
                        photoViewer.X3 = activity.getRequestedOrientation();
                    }
                    photoViewer.E.setRequestedOrientation(1);
                    break;
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.e9;
                photoViewer.p0.p();
                photoViewer.z(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new rra(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.e9;
                Activity activity3 = photoViewer.E;
                if (activity3 != null) {
                    photoViewer.Z3 = false;
                    photoViewer.Y3 = (byte) 1;
                    if (photoViewer.X3 == -10) {
                        photoViewer.X3 = activity3.getRequestedOrientation();
                    }
                    int rotation = ((WindowManager) photoViewer.E.getSystemService("window")).getDefaultDisplay().getRotation();
                    Activity activity4 = photoViewer.E;
                    if (rotation == 3) {
                        activity4.setRequestedOrientation(8);
                    } else {
                        activity4.setRequestedOrientation(0);
                    }
                    photoViewer.t2(false, false);
                    break;
                }
                break;
        }
    }
}
