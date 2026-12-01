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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ xe8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r4.startsWith("https://" + fg7.s1(r0.U).N2) == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x047e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        qh8 qh8Var;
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
                photoViewer.L(f3, photoViewer.D1.b.getStateMirror(), new ie8(photoViewer, (byte) 27));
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
                if (!photoViewer.K0() && (qh8Var = photoViewer.d) != null && qh8Var.d() != null && !photoViewer.d.d().isEmpty()) {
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
                a87 a87Var = photoViewer.S4;
                if (a87Var == null || !a87Var.q4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    a87 a87Var2 = photoViewer.S4;
                    if (a87Var2 != null && a87Var2.q4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.S4.K1;
                        final d73 d73Var = new d73();
                        ix5 J = ix5.J(photoViewer.f0, d73Var, photoViewer.p0, true);
                        J.d0(0.0f, -gl.M(46.0f));
                        byte b5 = 5;
                        J.Y(5);
                        a87 a87Var3 = photoViewer.S4;
                        if (a87Var3.W0 == null && a87Var3.X0 == null) {
                            String str2 = a87Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!bgc.h(i2).p() && !fg7.s1(photoViewer.U).M3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, ve6.M0(2131749069, null), new Runnable() { // from class: ne8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        d73 d73Var2 = d73Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.e9;
                                                if (!bgc.h(i3).p()) {
                                                    new np8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new p31(photoViewer2.f0, d73Var2).c(ve6.M0(2131754481, null)).j();
                                                    fg7.s1(i3).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof ov1) {
                                                        ov1 ov1Var = (ov1) eVar;
                                                        ov1Var.Za(photoViewer2.S4);
                                                        ov1Var.bb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.e9;
                                                if (!bgc.h(i3).p()) {
                                                    new np8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new p31(photoViewer2.f0, d73Var2).c(ve6.M0(2131754481, null)).j();
                                                    fg7.s1(i3).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof ov1) {
                                                        ov1 ov1Var2 = (ov1) eVar2;
                                                        ov1Var2.Za(photoViewer2.S4);
                                                        ov1Var2.bb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, ve6.M0(2131754939, null), new l68(photoViewer, d73Var, (byte) 7), false);
                                if ((photoViewer.l4 instanceof ov1) && !fg7.s1(i2).M3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, ve6.M0(2131746039, null), new Runnable() { // from class: ne8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b4;
                                            d73 d73Var2 = d73Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b6) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (!bgc.h(i3).p()) {
                                                        new np8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new p31(photoViewer2.f0, d73Var2).c(ve6.M0(2131754481, null)).j();
                                                        fg7.s1(i3).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof ov1) {
                                                            ov1 ov1Var = (ov1) eVar;
                                                            ov1Var.Za(photoViewer2.S4);
                                                            ov1Var.bb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (!bgc.h(i3).p()) {
                                                        new np8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new p31(photoViewer2.f0, d73Var2).c(ve6.M0(2131754481, null)).j();
                                                        fg7.s1(i3).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof ov1) {
                                                            ov1 ov1Var2 = (ov1) eVar2;
                                                            ov1Var2.Za(photoViewer2.S4);
                                                            ov1Var2.bb(photoViewer2.S4);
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
                        ix5 M = J.M();
                        a8 a8Var = new a8(0, d73Var, photoViewer.F, true, false);
                        a8Var.setItemHeight(44);
                        a8Var.j(ve6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.getTextView().setPadding(ve6.a0 ? 0 : gl.M(40.0f), 0, ve6.a0 ? gl.M(40.0f) : 0, 0);
                        a8Var.setOnClickListener(new eo1(J, b2));
                        M.r(a8Var, uxe.o(-1, -2));
                        M.r(new j8(photoViewer.F, d73Var), uxe.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(gl.K0(str3, false), fg7.s1(photoViewer.U).N2)) {
                                TextView textView = new TextView(photoViewer.F);
                                aub.X(textView, ctb.Xc, d73Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
                                textView.setMaxWidth(gl.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(y01.x(parse, null, null, y01.a(parse.getHost()), null));
                                int i3 = ctb.I5;
                                rf0 Y = ctb.Y(photoViewer.y0(i3), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                wtb M2 = aub.M(i3);
                                textView.setBackground(Y);
                                aub.j(textView, Y, null, M2, d73Var);
                                textView.setOnClickListener(new xy5(photoViewer, J, (byte) 21));
                                textView.setOnLongClickListener(new v0(photoViewer, d73Var, b5));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            aub.X(textView2, ctb.E8, d73Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
                            textView2.setMaxWidth(gl.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i4 = ctb.I5;
                            rf0 Y2 = ctb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            wtb M3 = aub.M(i4);
                            textView2.setBackground(Y2);
                            aub.j(textView2, Y2, null, M3, d73Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: me8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b3;
                                    d73 d73Var2 = d73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (gl.g(photoViewer2.S4.W0)) {
                                                new p31(a21.a(photoViewer2.F), d73Var2).i(ve6.M0(2131743839, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (gl.g(photoViewer2.S4.X0)) {
                                                new p31(a21.a(photoViewer2.F), d73Var2).i(ve6.M0(2131743839, null)).j();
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
                            aub.X(textView3, ctb.E8, d73Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
                            textView3.setMaxWidth(gl.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i5 = ctb.I5;
                            rf0 Y3 = ctb.Y(photoViewer.y0(i5), 0, 6);
                            wtb M4 = aub.M(i5);
                            textView3.setBackground(Y3);
                            aub.j(textView3, Y3, null, M4, d73Var);
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: me8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    d73 d73Var2 = d73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (gl.g(photoViewer2.S4.W0)) {
                                                new p31(a21.a(photoViewer2.F), d73Var2).i(ve6.M0(2131743839, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (gl.g(photoViewer2.S4.X0)) {
                                                new p31(a21.a(photoViewer2.F), d73Var2).i(ve6.M0(2131743839, null)).j();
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
                                aub.h(ctb.d7, d73Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = uxe.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, uxe.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, ve6.M0(2131744897, null), new m10(J, M, (byte) 8), false);
                        if (!bgc.h(i2).p()) {
                            J.b(R.drawable.msg_block2, ve6.M0(2131749069, null), new Runnable() { // from class: ne8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b3;
                                    d73 d73Var2 = d73Var;
                                    int i32 = i2;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (!bgc.h(i32).p()) {
                                                new np8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new p31(photoViewer2.f0, d73Var2).c(ve6.M0(2131754481, null)).j();
                                                fg7.s1(i32).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof ov1) {
                                                    ov1 ov1Var = (ov1) eVar;
                                                    ov1Var.Za(photoViewer2.S4);
                                                    ov1Var.bb(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (!bgc.h(i32).p()) {
                                                new np8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new p31(photoViewer2.f0, d73Var2).c(ve6.M0(2131754481, null)).j();
                                                fg7.s1(i32).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof ov1) {
                                                    ov1 ov1Var2 = (ov1) eVar2;
                                                    ov1Var2.Za(photoViewer2.S4);
                                                    ov1Var2.bb(photoViewer2.S4);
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
                a87 a87Var4 = photoViewer.S4;
                if (a87Var4 != null && a87Var4.D2(true)) {
                    fi2 fi2Var = photoViewer.K0;
                    a87 a87Var5 = photoViewer.S4;
                    LinearLayout linearLayout = fi2Var.b;
                    if (a87Var5 != null && (message = a87Var5.k) != null && message.media != null && a87Var5.D2(true)) {
                        int i7 = a87Var5.K1;
                        TLRPC.MessageMedia messageMedia = a87Var5.k.media;
                        ArrayList X = okc.X(i7, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i8 = 0;
                        while (i8 < X.size()) {
                            lkc lkcVar = (lkc) X.get(i8);
                            nkc a = lkcVar.a();
                            String concat = ve6.a0(str, str, 2131746170, Integer.valueOf(lkcVar.b())).concat(lkcVar.a ? " (" + ve6.M0(2131746169, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(gl.j0(a.g.size, false, false));
                                spannableStringBuilder.append(ve6.M0(2131746173, str));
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
                            c.setOnClickListener(new c0(fi2Var, a87Var5, lkcVar, (byte) 24));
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
                    ((LaunchActivity) activity2).u0(new uta(), false, true);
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
