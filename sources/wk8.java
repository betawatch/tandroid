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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ wk8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x020e, code lost:
    
        if (r5.startsWith("https://" + pk7.u1(r0.U).P2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        qn8 qn8Var;
        float f;
        TLRPC.Message message;
        byte b = this.a;
        byte b2 = 24;
        String str = null;
        float f2 = 0.0f;
        byte b3 = 2;
        final byte b4 = 0;
        final PhotoViewer photoViewer = this.b;
        int i = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                float f3 = -photoViewer.D1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.L(f3, photoViewer.D1.b.getStateMirror(), new gk8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (!photoViewer.f2 && !photoViewer.L0()) {
                    photoViewer.W1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                if (!photoViewer.L0() && (qn8Var = photoViewer.d) != null && qn8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.B2(!photoViewer.L, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.f9;
                photoViewer.Z0(true);
                photoViewer.v(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.f9;
                fc7 fc7Var = photoViewer.S4;
                if (fc7Var == null || !fc7Var.A4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    fc7 fc7Var2 = photoViewer.S4;
                    if (fc7Var2 != null && fc7Var2.A4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.S4.K1;
                        final n83 n83Var = new n83();
                        g16 J = g16.J(photoViewer.f0, n83Var, photoViewer.p0, true);
                        J.d0(0.0f, -bm.M(46.0f));
                        J.Y(5);
                        fc7 fc7Var3 = photoViewer.S4;
                        if (fc7Var3.W0 == null && fc7Var3.X0 == null) {
                            String str2 = fc7Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!znc.h(i2).p() && !pk7.u1(photoViewer.U).P3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, wi6.M0(2131748995, null), new Runnable() { // from class: lk8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        n83 n83Var2 = n83Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.f9;
                                                if (!znc.h(i3).p()) {
                                                    new lv8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new j41(photoViewer2.f0, n83Var2).c(wi6.M0(2131754481, null)).j();
                                                    pk7.u1(i3).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof zv1) {
                                                        zv1 zv1Var = (zv1) eVar;
                                                        zv1Var.Za(photoViewer2.S4);
                                                        zv1Var.bb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.f9;
                                                if (!znc.h(i3).p()) {
                                                    new lv8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new j41(photoViewer2.f0, n83Var2).c(wi6.M0(2131754481, null)).j();
                                                    pk7.u1(i3).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof zv1) {
                                                        zv1 zv1Var2 = (zv1) eVar2;
                                                        zv1Var2.Za(photoViewer2.S4);
                                                        zv1Var2.bb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, wi6.M0(2131754939, null), new b08(photoViewer, n83Var, (byte) 27), false);
                                if ((photoViewer.l4 instanceof zv1) && !pk7.u1(i2).P3()) {
                                    J.k();
                                    final byte b5 = 1;
                                    J.b(R.drawable.msg_cancel, wi6.M0(2131745912, null), new Runnable() { // from class: lk8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b5;
                                            n83 n83Var2 = n83Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b52) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.f9;
                                                    if (!znc.h(i3).p()) {
                                                        new lv8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new j41(photoViewer2.f0, n83Var2).c(wi6.M0(2131754481, null)).j();
                                                        pk7.u1(i3).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof zv1) {
                                                            zv1 zv1Var = (zv1) eVar;
                                                            zv1Var.Za(photoViewer2.S4);
                                                            zv1Var.bb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.f9;
                                                    if (!znc.h(i3).p()) {
                                                        new lv8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new j41(photoViewer2.f0, n83Var2).c(wi6.M0(2131754481, null)).j();
                                                        pk7.u1(i3).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof zv1) {
                                                            zv1 zv1Var2 = (zv1) eVar2;
                                                            zv1Var2.Za(photoViewer2.S4);
                                                            zv1Var2.bb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            if (J.A() <= 0) {
                                J.c0();
                                break;
                            }
                        }
                        g16 M = J.M();
                        c8 c8Var = new c8(0, n83Var, photoViewer.F, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(wi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(wi6.a0 ? 0 : bm.M(40.0f), 0, wi6.a0 ? bm.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new oo1(J, b3));
                        M.r(c8Var, n6f.o(-1, -2));
                        M.r(new l8(photoViewer.F, n83Var), n6f.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(bm.L0(str3, false), pk7.u1(photoViewer.U).P2)) {
                                TextView textView = new TextView(photoViewer.F);
                                r1c.X(textView, p0c.Rc, n83Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
                                textView.setMaxWidth(bm.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(s11.x(parse, null, null, s11.a(parse.getHost()), null));
                                int i3 = p0c.C5;
                                tx9 W = p0c.W(photoViewer.z0(i3), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                n1c M2 = r1c.M(i3);
                                textView.setBackground(W);
                                r1c.j(textView, W, null, M2, n83Var);
                                textView.setOnClickListener(new sy5(photoViewer, J, b2));
                                textView.setOnLongClickListener(new v0(photoViewer, n83Var, (byte) 7));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            r1c.X(textView2, p0c.y8, n83Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
                            textView2.setMaxWidth(bm.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i4 = p0c.C5;
                            tx9 W2 = p0c.W(photoViewer.z0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            n1c M3 = r1c.M(i4);
                            textView2.setBackground(W2);
                            r1c.j(textView2, W2, null, M3, n83Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: kk8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    n83 n83Var2 = n83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.W0)) {
                                                new j41(u21.a(photoViewer2.F), n83Var2).i(wi6.M0(2131743671, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.X0)) {
                                                new j41(u21.a(photoViewer2.F), n83Var2).i(wi6.M0(2131743671, null)).j();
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
                            r1c.X(textView3, p0c.y8, n83Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
                            textView3.setMaxWidth(bm.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i5 = p0c.C5;
                            tx9 W3 = p0c.W(photoViewer.z0(i5), 0, 6);
                            n1c M4 = r1c.M(i5);
                            textView3.setBackground(W3);
                            r1c.j(textView3, W3, null, M4, n83Var);
                            final byte b6 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: kk8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b62 = b6;
                                    n83 n83Var2 = n83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.W0)) {
                                                new j41(u21.a(photoViewer2.F), n83Var2).i(wi6.M0(2131743671, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.X0)) {
                                                new j41(u21.a(photoViewer2.F), n83Var2).i(wi6.M0(2131743671, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView3);
                        }
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            View view2 = (View) arrayList.get(i6);
                            if (i6 > 0) {
                                FrameLayout frameLayout = new FrameLayout(photoViewer.F);
                                r1c.h(p0c.X6, n83Var, frameLayout);
                                LinearLayout.LayoutParams o = n6f.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            }
                            M.r(view2, n6f.o(-1, -2));
                        }
                        J.b(R.drawable.msg_channel, wi6.M0(2131744729, null), new j20(J, M, (byte) 8), false);
                        if (!znc.h(i2).p()) {
                            J.b(R.drawable.msg_block2, wi6.M0(2131748995, null), new Runnable() { // from class: lk8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    n83 n83Var2 = n83Var;
                                    int i32 = i2;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b52) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (!znc.h(i32).p()) {
                                                new lv8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new j41(photoViewer2.f0, n83Var2).c(wi6.M0(2131754481, null)).j();
                                                pk7.u1(i32).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof zv1) {
                                                    zv1 zv1Var = (zv1) eVar;
                                                    zv1Var.Za(photoViewer2.S4);
                                                    zv1Var.bb(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (!znc.h(i32).p()) {
                                                new lv8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new j41(photoViewer2.f0, n83Var2).c(wi6.M0(2131754481, null)).j();
                                                pk7.u1(i32).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof zv1) {
                                                    zv1 zv1Var2 = (zv1) eVar2;
                                                    zv1Var2.Za(photoViewer2.S4);
                                                    zv1Var2.bb(photoViewer2.S4);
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
                        if (J.A() <= 0) {
                        }
                    }
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.f9;
                fc7 fc7Var4 = photoViewer.S4;
                if (fc7Var4 != null && fc7Var4.J2(true)) {
                    nj2 nj2Var = photoViewer.K0;
                    fc7 fc7Var5 = photoViewer.S4;
                    LinearLayout linearLayout = nj2Var.b;
                    if (fc7Var5 != null && (message = fc7Var5.k) != null && message.media != null && fc7Var5.J2(true)) {
                        int i7 = fc7Var5.K1;
                        TLRPC.MessageMedia messageMedia = fc7Var5.k.media;
                        ArrayList X = ctc.X(i7, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i8 = 0;
                        while (i8 < X.size()) {
                            zsc zscVar = (zsc) X.get(i8);
                            btc a = zscVar.a();
                            Object[] objArr = new Object[i];
                            objArr[0] = Integer.valueOf(zscVar.b());
                            String concat = wi6.a0(str, str, 2131746043, objArr).concat(zscVar.a ? " (" + wi6.M0(2131746042, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(bm.j0(a.g.size, false, false));
                                spannableStringBuilder.append(wi6.M0(2131746046, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                gp2 gp2Var = new gp2(R.drawable.msg_mini_arrow_mediabold, 0);
                                gp2Var.w = 90.0f;
                                float M5 = bm.M(1.0f);
                                gp2Var.r = f2;
                                gp2Var.s = M5;
                                gp2Var.H = 0.85f;
                                spannableString.setSpan(gp2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(bm.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(nj2Var, fc7Var5, zscVar, b2));
                            c.setSelectorColor(268435455);
                            i8++;
                            str = null;
                            f2 = 0.0f;
                            i = 1;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                e30 e30Var = photoViewer.G;
                if (e30Var != null && e30Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.G.getActionBarMenuOnItemClick().b(2);
                    photoViewer.p0.U(null, null);
                    break;
                }
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.f9;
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
                Drawable[] drawableArr8 = PhotoViewer.f9;
                photoViewer.p0.p();
                photoViewer.C(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).v0(new m0b(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.f9;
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
                    photoViewer.u2(false, false);
                    break;
                }
                break;
        }
    }
}
