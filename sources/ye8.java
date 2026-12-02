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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ye8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r4.startsWith("https://" + fg7.s1(r0.U).N2) == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x047f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        rh8 rh8Var;
        float f;
        int i;
        TLRPC.Message message;
        byte b = this.a;
        String str = null;
        float f2 = 0.0f;
        byte b2 = 2;
        final byte b3 = 0;
        final PhotoViewer photoViewer = this.b;
        final byte b4 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                float f3 = -photoViewer.D1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.L(f3, photoViewer.D1.b.getStateMirror(), new je8(photoViewer, (byte) 27));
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
                if (!photoViewer.K0() && (rh8Var = photoViewer.d) != null && rh8Var.d() != null && !photoViewer.d.d().isEmpty()) {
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
                z77 z77Var = photoViewer.S4;
                if (z77Var == null || !z77Var.q4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    z77 z77Var2 = photoViewer.S4;
                    if (z77Var2 != null && z77Var2.q4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.S4.K1;
                        final d73 d73Var = new d73();
                        hx5 J = hx5.J(photoViewer.f0, d73Var, photoViewer.p0, true);
                        J.d0(0.0f, -gl.M(46.0f));
                        byte b5 = 5;
                        J.Y(5);
                        z77 z77Var3 = photoViewer.S4;
                        if (z77Var3.W0 == null && z77Var3.X0 == null) {
                            String str2 = z77Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!dgc.h(i2).p() && !fg7.s1(photoViewer.U).M3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, ue6.M0(2131749069, null), new Runnable() { // from class: oe8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        d73 d73Var2 = d73Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.e9;
                                                if (!dgc.h(i3).p()) {
                                                    new op8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new p31(photoViewer2.f0, d73Var2).c(ue6.M0(2131754481, null)).j();
                                                    fg7.s1(i3).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof ov1) {
                                                        ov1 ov1Var = (ov1) eVar;
                                                        ov1Var.ab(photoViewer2.S4);
                                                        ov1Var.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.e9;
                                                if (!dgc.h(i3).p()) {
                                                    new op8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new p31(photoViewer2.f0, d73Var2).c(ue6.M0(2131754481, null)).j();
                                                    fg7.s1(i3).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof ov1) {
                                                        ov1 ov1Var2 = (ov1) eVar2;
                                                        ov1Var2.ab(photoViewer2.S4);
                                                        ov1Var2.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, ue6.M0(2131754939, null), new n68(photoViewer, d73Var, (byte) 8), false);
                                if ((photoViewer.l4 instanceof ov1) && !fg7.s1(i2).M3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, ue6.M0(2131746034, null), new Runnable() { // from class: oe8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b4;
                                            d73 d73Var2 = d73Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b6) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (!dgc.h(i3).p()) {
                                                        new op8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new p31(photoViewer2.f0, d73Var2).c(ue6.M0(2131754481, null)).j();
                                                        fg7.s1(i3).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof ov1) {
                                                            ov1 ov1Var = (ov1) eVar;
                                                            ov1Var.ab(photoViewer2.S4);
                                                            ov1Var.cb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (!dgc.h(i3).p()) {
                                                        new op8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new p31(photoViewer2.f0, d73Var2).c(ue6.M0(2131754481, null)).j();
                                                        fg7.s1(i3).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof ov1) {
                                                            ov1 ov1Var2 = (ov1) eVar2;
                                                            ov1Var2.ab(photoViewer2.S4);
                                                            ov1Var2.cb(photoViewer2.S4);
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
                        hx5 M = J.M();
                        a8 a8Var = new a8(0, d73Var, photoViewer.F, true, false);
                        a8Var.setItemHeight(44);
                        a8Var.j(ue6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.getTextView().setPadding(ue6.a0 ? 0 : gl.M(40.0f), 0, ue6.a0 ? gl.M(40.0f) : 0, 0);
                        a8Var.setOnClickListener(new eo1(J, b2));
                        M.r(a8Var, vxe.o(-1, -2));
                        M.r(new j8(photoViewer.F, d73Var), vxe.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(gl.K0(str3, false), fg7.s1(photoViewer.U).N2)) {
                                TextView textView = new TextView(photoViewer.F);
                                cub.X(textView, etb.Xc, d73Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
                                textView.setMaxWidth(gl.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(y01.x(parse, null, null, y01.a(parse.getHost()), null));
                                int i3 = etb.I5;
                                rf0 Y = etb.Y(photoViewer.y0(i3), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                ytb M2 = cub.M(i3);
                                textView.setBackground(Y);
                                cub.j(textView, Y, null, M2, d73Var);
                                textView.setOnClickListener(new wy5(photoViewer, J, (byte) 21));
                                textView.setOnLongClickListener(new v0(photoViewer, d73Var, b5));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            cub.X(textView2, etb.E8, d73Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
                            textView2.setMaxWidth(gl.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i4 = etb.I5;
                            rf0 Y2 = etb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            ytb M3 = cub.M(i4);
                            textView2.setBackground(Y2);
                            cub.j(textView2, Y2, null, M3, d73Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: ne8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b3;
                                    d73 d73Var2 = d73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (gl.g(photoViewer2.S4.W0)) {
                                                new p31(a21.a(photoViewer2.F), d73Var2).i(ue6.M0(2131743834, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (gl.g(photoViewer2.S4.X0)) {
                                                new p31(a21.a(photoViewer2.F), d73Var2).i(ue6.M0(2131743834, null)).j();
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
                            cub.X(textView3, etb.E8, d73Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
                            textView3.setMaxWidth(gl.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i5 = etb.I5;
                            rf0 Y3 = etb.Y(photoViewer.y0(i5), 0, 6);
                            ytb M4 = cub.M(i5);
                            textView3.setBackground(Y3);
                            cub.j(textView3, Y3, null, M4, d73Var);
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: ne8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    d73 d73Var2 = d73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (gl.g(photoViewer2.S4.W0)) {
                                                new p31(a21.a(photoViewer2.F), d73Var2).i(ue6.M0(2131743834, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (gl.g(photoViewer2.S4.X0)) {
                                                new p31(a21.a(photoViewer2.F), d73Var2).i(ue6.M0(2131743834, null)).j();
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
                                cub.h(etb.d7, d73Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = vxe.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, vxe.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, ue6.M0(2131744892, null), new m10(J, M, (byte) 8), false);
                        if (!dgc.h(i2).p()) {
                            J.b(R.drawable.msg_block2, ue6.M0(2131749069, null), new Runnable() { // from class: oe8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b3;
                                    d73 d73Var2 = d73Var;
                                    int i32 = i2;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (!dgc.h(i32).p()) {
                                                new op8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new p31(photoViewer2.f0, d73Var2).c(ue6.M0(2131754481, null)).j();
                                                fg7.s1(i32).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof ov1) {
                                                    ov1 ov1Var = (ov1) eVar;
                                                    ov1Var.ab(photoViewer2.S4);
                                                    ov1Var.cb(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (!dgc.h(i32).p()) {
                                                new op8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new p31(photoViewer2.f0, d73Var2).c(ue6.M0(2131754481, null)).j();
                                                fg7.s1(i32).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof ov1) {
                                                    ov1 ov1Var2 = (ov1) eVar2;
                                                    ov1Var2.ab(photoViewer2.S4);
                                                    ov1Var2.cb(photoViewer2.S4);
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
                Drawable[] drawableArr6 = PhotoViewer.e9;
                z77 z77Var4 = photoViewer.S4;
                if (z77Var4 != null && z77Var4.D2(true)) {
                    fi2 fi2Var = photoViewer.K0;
                    z77 z77Var5 = photoViewer.S4;
                    LinearLayout linearLayout = fi2Var.b;
                    if (z77Var5 != null && (message = z77Var5.k) != null && message.media != null && z77Var5.D2(true)) {
                        int i7 = z77Var5.K1;
                        TLRPC.MessageMedia messageMedia = z77Var5.k.media;
                        ArrayList X = rkc.X(i7, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i8 = 0;
                        while (i8 < X.size()) {
                            okc okcVar = (okc) X.get(i8);
                            qkc a = okcVar.a();
                            String concat = ue6.a0(str, str, 2131746165, Integer.valueOf(okcVar.b())).concat(okcVar.a ? " (" + ue6.M0(2131746164, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(gl.j0(a.g.size, false, false));
                                spannableStringBuilder.append(ue6.M0(2131746168, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                zn2 zn2Var = new zn2(R.drawable.msg_mini_arrow_mediabold, 0);
                                zn2Var.w = 90.0f;
                                float M5 = gl.M(1.0f);
                                zn2Var.r = f2;
                                zn2Var.s = M5;
                                zn2Var.H = 0.85f;
                                spannableString.setSpan(zn2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(gl.j0(a.g.size, false, false));
                            }
                            a8 c = r7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(fi2Var, z77Var5, okcVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i8++;
                            str = null;
                            f2 = 0.0f;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                h20 h20Var = photoViewer.G;
                if (h20Var != null && h20Var.getActionBarMenuOnItemClick() != null) {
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
                photoViewer.A(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new vta(), false, true);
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
