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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ wp8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0212, code lost:
    
        if (r5.startsWith("https://" + ep7.s1(r0.X).S2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ps8 ps8Var;
        float f;
        int i;
        TLRPC.Message message;
        yzc yzcVar;
        byte b = this.a;
        byte b2 = 24;
        float f2 = 0.0f;
        byte b3 = 2;
        final byte b4 = 0;
        final PhotoViewer photoViewer = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                float f3 = -photoViewer.G1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.J(f3, photoViewer.G1.b.getStateMirror(), new hp8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (!photoViewer.i2 && !photoViewer.K0()) {
                    photoViewer.V1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                if (!photoViewer.K0() && (ps8Var = photoViewer.d) != null && ps8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.A2(!photoViewer.O, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.i9;
                photoViewer.Y0(true);
                photoViewer.u(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.i9;
                ug7 ug7Var = photoViewer.V4;
                if (ug7Var == null || !ug7Var.v4()) {
                    if (photoViewer.J.y0.a()) {
                        photoViewer.s0.U(null, null);
                        break;
                    }
                } else {
                    ug7 ug7Var2 = photoViewer.V4;
                    if (ug7Var2 != null && ug7Var2.v4() && photoViewer.s0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.V4.K1;
                        final y93 y93Var = new y93();
                        y56 J = y56.J(photoViewer.i0, y93Var, photoViewer.s0, true);
                        J.d0(0.0f, -cm.M(46.0f));
                        J.Y(5);
                        ug7 ug7Var3 = photoViewer.V4;
                        if (ug7Var3.W0 == null && ug7Var3.X0 == null) {
                            String str = ug7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!ztc.h(i3).p() && !ep7.s1(photoViewer.X).N3() && !photoViewer.V4.b1) {
                                J.b(R.drawable.msg_block2, on6.M0(2131749008, null), new Runnable() { // from class: mp8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        y93 y93Var2 = y93Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.i9;
                                                if (!ztc.h(i4).p()) {
                                                    new m09(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new d51(photoViewer2.i0, y93Var2).c(on6.M0(2131754481, null)).j();
                                                    ep7.s1(i4).n0(true);
                                                    e eVar = photoViewer2.o4;
                                                    if (eVar instanceof zw1) {
                                                        zw1 zw1Var = (zw1) eVar;
                                                        zw1Var.eb(photoViewer2.V4);
                                                        zw1Var.gb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.i9;
                                                if (!ztc.h(i4).p()) {
                                                    new m09(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new d51(photoViewer2.i0, y93Var2).c(on6.M0(2131754481, null)).j();
                                                    ep7.s1(i4).n0(true);
                                                    e eVar2 = photoViewer2.o4;
                                                    if (eVar2 instanceof zw1) {
                                                        zw1 zw1Var2 = (zw1) eVar2;
                                                        zw1Var2.eb(photoViewer2.V4);
                                                        zw1Var2.gb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.V4.b1) {
                                J.b(R.drawable.msg_info, on6.M0(2131754939, null), new ik8(photoViewer, y93Var, (byte) 4), false);
                                if ((photoViewer.o4 instanceof zw1) && !ep7.s1(i3).N3()) {
                                    J.k();
                                    final byte b5 = 1;
                                    J.b(R.drawable.msg_cancel, on6.M0(2131745926, null), new Runnable() { // from class: mp8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b5;
                                            y93 y93Var2 = y93Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b52) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.i9;
                                                    if (!ztc.h(i4).p()) {
                                                        new m09(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d51(photoViewer2.i0, y93Var2).c(on6.M0(2131754481, null)).j();
                                                        ep7.s1(i4).n0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof zw1) {
                                                            zw1 zw1Var = (zw1) eVar;
                                                            zw1Var.eb(photoViewer2.V4);
                                                            zw1Var.gb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.i9;
                                                    if (!ztc.h(i4).p()) {
                                                        new m09(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d51(photoViewer2.i0, y93Var2).c(on6.M0(2131754481, null)).j();
                                                        ep7.s1(i4).n0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof zw1) {
                                                            zw1 zw1Var2 = (zw1) eVar2;
                                                            zw1Var2.eb(photoViewer2.V4);
                                                            zw1Var2.gb(photoViewer2.V4);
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
                        y56 M = J.M();
                        c8 c8Var = new c8(0, y93Var, photoViewer.I, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(on6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(on6.a0 ? 0 : cm.M(40.0f), 0, on6.a0 ? cm.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new lp1(J, b3));
                        M.r(c8Var, zdf.o(-1, -2));
                        M.r(new l8(photoViewer.I, y93Var), zdf.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.V4.T0;
                        if (str2 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(cm.K0(str2, false), ep7.s1(photoViewer.X).S2)) {
                                TextView textView = new TextView(photoViewer.I);
                                m7c.X(textView, j6c.Rc, y93Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(cm.M(18.0f), cm.M(10.0f), cm.M(18.0f), cm.M(10.0f));
                                textView.setMaxWidth(cm.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.V4.T0);
                                textView.setText(l21.x(parse, null, null, l21.a(parse.getHost()), null));
                                int i4 = j6c.C5;
                                w2a V = j6c.V(photoViewer.x0(i4), 0, photoViewer.V4.X0 == null ? 6 : 0);
                                i7c M2 = m7c.M(i4);
                                textView.setBackground(V);
                                m7c.j(textView, V, null, M2, y93Var);
                                textView.setOnClickListener(new k36(photoViewer, J, b2));
                                textView.setOnLongClickListener(new u0(photoViewer, y93Var, (byte) 7));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.V4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.I);
                            m7c.X(textView2, j6c.y8, y93Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(cm.M(18.0f), cm.M(10.0f), cm.M(18.0f), cm.M(10.0f));
                            textView2.setMaxWidth(cm.M(f));
                            textView2.setText(photoViewer.V4.W0);
                            int i5 = j6c.C5;
                            w2a V2 = j6c.V(photoViewer.x0(i5), 0, photoViewer.V4.X0 == null ? 6 : 0);
                            i7c M3 = m7c.M(i5);
                            textView2.setBackground(V2);
                            m7c.j(textView2, V2, null, M3, y93Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: lp8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    y93 y93Var2 = y93Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (cm.g(photoViewer2.V4.W0)) {
                                                new d51(p31.a(photoViewer2.I), y93Var2).i(on6.M0(2131743714, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (cm.g(photoViewer2.V4.X0)) {
                                                new d51(p31.a(photoViewer2.I), y93Var2).i(on6.M0(2131743714, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView2);
                        }
                        if (photoViewer.V4.X0 != null) {
                            TextView textView3 = new TextView(photoViewer.I);
                            m7c.X(textView3, j6c.y8, y93Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(cm.M(18.0f), cm.M(10.0f), cm.M(18.0f), cm.M(10.0f));
                            textView3.setMaxWidth(cm.M(f));
                            textView3.setText(photoViewer.V4.X0);
                            int i6 = j6c.C5;
                            w2a V3 = j6c.V(photoViewer.x0(i6), 0, 6);
                            i7c M4 = m7c.M(i6);
                            textView3.setBackground(V3);
                            m7c.j(textView3, V3, null, M4, y93Var);
                            final byte b6 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: lp8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b62 = b6;
                                    y93 y93Var2 = y93Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (cm.g(photoViewer2.V4.W0)) {
                                                new d51(p31.a(photoViewer2.I), y93Var2).i(on6.M0(2131743714, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (cm.g(photoViewer2.V4.X0)) {
                                                new d51(p31.a(photoViewer2.I), y93Var2).i(on6.M0(2131743714, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView3);
                        }
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            View view2 = (View) arrayList.get(i7);
                            if (i7 > 0) {
                                FrameLayout frameLayout = new FrameLayout(photoViewer.I);
                                m7c.h(j6c.X6, y93Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = zdf.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, zdf.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, on6.M0(2131744772, null), new t20(J, M, (byte) 8), false);
                        if (!ztc.h(i3).p()) {
                            J.b(R.drawable.msg_block2, on6.M0(2131749008, null), new Runnable() { // from class: mp8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    y93 y93Var2 = y93Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b52) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (!ztc.h(i42).p()) {
                                                new m09(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new d51(photoViewer2.i0, y93Var2).c(on6.M0(2131754481, null)).j();
                                                ep7.s1(i42).n0(true);
                                                e eVar = photoViewer2.o4;
                                                if (eVar instanceof zw1) {
                                                    zw1 zw1Var = (zw1) eVar;
                                                    zw1Var.eb(photoViewer2.V4);
                                                    zw1Var.gb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (!ztc.h(i42).p()) {
                                                new m09(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new d51(photoViewer2.i0, y93Var2).c(on6.M0(2131754481, null)).j();
                                                ep7.s1(i42).n0(true);
                                                e eVar2 = photoViewer2.o4;
                                                if (eVar2 instanceof zw1) {
                                                    zw1 zw1Var2 = (zw1) eVar2;
                                                    zw1Var2.eb(photoViewer2.V4);
                                                    zw1Var2.gb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, false);
                        }
                        if (photoViewer.V4.b1) {
                        }
                        if (J.A() <= 0) {
                        }
                    }
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.i9;
                ug7 ug7Var4 = photoViewer.V4;
                if (ug7Var4 != null && ug7Var4.I2(true)) {
                    qk2 qk2Var = photoViewer.N0;
                    ug7 ug7Var5 = photoViewer.V4;
                    LinearLayout linearLayout = qk2Var.b;
                    if (ug7Var5 != null && (message = ug7Var5.k) != null && message.media != null && ug7Var5.I2(true)) {
                        int i8 = ug7Var5.K1;
                        TLRPC.MessageMedia messageMedia = ug7Var5.k.media;
                        ArrayList X = b0d.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            yzc yzcVar2 = (yzc) X.get(i9);
                            a0d a = yzcVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(yzcVar2.b());
                            String concat = on6.a0(null, null, 2131746057, objArr).concat(yzcVar2.a ? " (" + on6.M0(2131746056, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                yzcVar = yzcVar2;
                                spannableStringBuilder.append(cm.j0(a.g.size, false, false));
                                spannableStringBuilder.append(on6.M0(2131746060, null));
                            } else {
                                yzcVar = yzcVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                mq2 mq2Var = new mq2(R.drawable.msg_mini_arrow_mediabold, 0);
                                mq2Var.w = 90.0f;
                                float M5 = cm.M(1.0f);
                                mq2Var.r = f2;
                                mq2Var.s = M5;
                                mq2Var.K = 0.85f;
                                spannableString.setSpan(mq2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(cm.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new b0(qk2Var, ug7Var5, yzcVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        photoViewer.x0.b();
                        break;
                    }
                }
                o30 o30Var = photoViewer.J;
                if (o30Var != null && o30Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.J.getActionBarMenuOnItemClick().b(2);
                    photoViewer.s0.U(null, null);
                    break;
                }
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.i9;
                Activity activity = photoViewer.H;
                if (activity != null) {
                    photoViewer.c4 = false;
                    photoViewer.b4 = (byte) 2;
                    if (photoViewer.a4 == -10) {
                        photoViewer.a4 = activity.getRequestedOrientation();
                    }
                    photoViewer.H.setRequestedOrientation(1);
                    break;
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer.s0.p();
                photoViewer.A(false, false);
                Activity activity2 = photoViewer.H;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new k6b(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.i9;
                Activity activity3 = photoViewer.H;
                if (activity3 != null) {
                    photoViewer.c4 = false;
                    photoViewer.b4 = (byte) 1;
                    if (photoViewer.a4 == -10) {
                        photoViewer.a4 = activity3.getRequestedOrientation();
                    }
                    int rotation = ((WindowManager) photoViewer.H.getSystemService("window")).getDefaultDisplay().getRotation();
                    Activity activity4 = photoViewer.H;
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
