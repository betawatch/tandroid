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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ wg8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r4.startsWith("https://" + kh7.s1(r0.U).P2) == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x047d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        oj8 oj8Var;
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
                photoViewer.L(f3, photoViewer.D1.b.getStateMirror(), new hg8(photoViewer, (byte) 27));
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
                if (!photoViewer.K0() && (oj8Var = photoViewer.d) != null && oj8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.A2(!photoViewer.L, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.e9;
                photoViewer.Y0(true);
                photoViewer.v(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.e9;
                e97 e97Var = photoViewer.S4;
                if (e97Var == null || !e97Var.r4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    e97 e97Var2 = photoViewer.S4;
                    if (e97Var2 != null && e97Var2.r4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.S4.K1;
                        final w73 w73Var = new w73();
                        ny5 J = ny5.J(photoViewer.f0, w73Var, photoViewer.p0, true);
                        J.d0(0.0f, -pl.M(46.0f));
                        byte b5 = 5;
                        J.Y(5);
                        e97 e97Var3 = photoViewer.S4;
                        if (e97Var3.W0 == null && e97Var3.X0 == null) {
                            String str2 = e97Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!nic.h(i2).p() && !kh7.s1(photoViewer.U).N3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, ag6.M0(2131749069, null), new Runnable() { // from class: mg8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        w73 w73Var2 = w73Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.e9;
                                                if (!nic.h(i3).p()) {
                                                    new mr8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new c41(photoViewer2.f0, w73Var2).c(ag6.M0(2131754481, null)).j();
                                                    kh7.s1(i3).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof bw1) {
                                                        bw1 bw1Var = (bw1) eVar;
                                                        bw1Var.ab(photoViewer2.S4);
                                                        bw1Var.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.e9;
                                                if (!nic.h(i3).p()) {
                                                    new mr8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new c41(photoViewer2.f0, w73Var2).c(ag6.M0(2131754481, null)).j();
                                                    kh7.s1(i3).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof bw1) {
                                                        bw1 bw1Var2 = (bw1) eVar2;
                                                        bw1Var2.ab(photoViewer2.S4);
                                                        bw1Var2.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, ag6.M0(2131754939, null), new s38(photoViewer, w73Var, (byte) 18), false);
                                if ((photoViewer.l4 instanceof bw1) && !kh7.s1(i2).N3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, ag6.M0(2131745994, null), new Runnable() { // from class: mg8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b4;
                                            w73 w73Var2 = w73Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b6) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (!nic.h(i3).p()) {
                                                        new mr8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new c41(photoViewer2.f0, w73Var2).c(ag6.M0(2131754481, null)).j();
                                                        kh7.s1(i3).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof bw1) {
                                                            bw1 bw1Var = (bw1) eVar;
                                                            bw1Var.ab(photoViewer2.S4);
                                                            bw1Var.cb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (!nic.h(i3).p()) {
                                                        new mr8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new c41(photoViewer2.f0, w73Var2).c(ag6.M0(2131754481, null)).j();
                                                        kh7.s1(i3).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof bw1) {
                                                            bw1 bw1Var2 = (bw1) eVar2;
                                                            bw1Var2.ab(photoViewer2.S4);
                                                            bw1Var2.cb(photoViewer2.S4);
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
                        ny5 M = J.M();
                        b8 b8Var = new b8(0, w73Var, photoViewer.F, true, false);
                        b8Var.setItemHeight(44);
                        b8Var.j(ag6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        b8Var.getTextView().setPadding(ag6.a0 ? 0 : pl.M(40.0f), 0, ag6.a0 ? pl.M(40.0f) : 0, 0);
                        b8Var.setOnClickListener(new jo1(J, b2));
                        M.r(b8Var, j0f.o(-1, -2));
                        M.r(new k8(photoViewer.F, w73Var), j0f.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(pl.K0(str3, false), kh7.s1(photoViewer.U).P2)) {
                                TextView textView = new TextView(photoViewer.F);
                                jwb.X(textView, lvb.Xc, w73Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(pl.M(18.0f), pl.M(10.0f), pl.M(18.0f), pl.M(10.0f));
                                textView.setMaxWidth(pl.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(l11.x(parse, null, null, l11.a(parse.getHost()), null));
                                int i3 = lvb.I5;
                                fg0 Y = lvb.Y(photoViewer.y0(i3), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                fwb M2 = jwb.M(i3);
                                textView.setBackground(Y);
                                jwb.j(textView, Y, null, M2, w73Var);
                                textView.setOnClickListener(new cy5(photoViewer, J));
                                textView.setOnLongClickListener(new v0(photoViewer, w73Var, b5));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            jwb.X(textView2, lvb.E8, w73Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(pl.M(18.0f), pl.M(10.0f), pl.M(18.0f), pl.M(10.0f));
                            textView2.setMaxWidth(pl.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i4 = lvb.I5;
                            fg0 Y2 = lvb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            fwb M3 = jwb.M(i4);
                            textView2.setBackground(Y2);
                            jwb.j(textView2, Y2, null, M3, w73Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: lg8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b3;
                                    w73 w73Var2 = w73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (pl.g(photoViewer2.S4.W0)) {
                                                new c41(n21.a(photoViewer2.F), w73Var2).i(ag6.M0(2131743788, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (pl.g(photoViewer2.S4.X0)) {
                                                new c41(n21.a(photoViewer2.F), w73Var2).i(ag6.M0(2131743788, null)).j();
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
                            jwb.X(textView3, lvb.E8, w73Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(pl.M(18.0f), pl.M(10.0f), pl.M(18.0f), pl.M(10.0f));
                            textView3.setMaxWidth(pl.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i5 = lvb.I5;
                            fg0 Y3 = lvb.Y(photoViewer.y0(i5), 0, 6);
                            fwb M4 = jwb.M(i5);
                            textView3.setBackground(Y3);
                            jwb.j(textView3, Y3, null, M4, w73Var);
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: lg8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    w73 w73Var2 = w73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (pl.g(photoViewer2.S4.W0)) {
                                                new c41(n21.a(photoViewer2.F), w73Var2).i(ag6.M0(2131743788, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (pl.g(photoViewer2.S4.X0)) {
                                                new c41(n21.a(photoViewer2.F), w73Var2).i(ag6.M0(2131743788, null)).j();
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
                                jwb.h(lvb.d7, w73Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = j0f.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, j0f.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, ag6.M0(2131744846, null), new a20(J, M, (byte) 8), false);
                        if (!nic.h(i2).p()) {
                            J.b(R.drawable.msg_block2, ag6.M0(2131749069, null), new Runnable() { // from class: mg8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b3;
                                    w73 w73Var2 = w73Var;
                                    int i32 = i2;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (!nic.h(i32).p()) {
                                                new mr8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new c41(photoViewer2.f0, w73Var2).c(ag6.M0(2131754481, null)).j();
                                                kh7.s1(i32).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof bw1) {
                                                    bw1 bw1Var = (bw1) eVar;
                                                    bw1Var.ab(photoViewer2.S4);
                                                    bw1Var.cb(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (!nic.h(i32).p()) {
                                                new mr8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new c41(photoViewer2.f0, w73Var2).c(ag6.M0(2131754481, null)).j();
                                                kh7.s1(i32).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof bw1) {
                                                    bw1 bw1Var2 = (bw1) eVar2;
                                                    bw1Var2.ab(photoViewer2.S4);
                                                    bw1Var2.cb(photoViewer2.S4);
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
                e97 e97Var4 = photoViewer.S4;
                if (e97Var4 != null && e97Var4.E2(true)) {
                    si2 si2Var = photoViewer.K0;
                    e97 e97Var5 = photoViewer.S4;
                    LinearLayout linearLayout = si2Var.b;
                    if (e97Var5 != null && (message = e97Var5.k) != null && message.media != null && e97Var5.E2(true)) {
                        int i7 = e97Var5.K1;
                        TLRPC.MessageMedia messageMedia = e97Var5.k.media;
                        ArrayList X = bnc.X(i7, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i8 = 0;
                        while (i8 < X.size()) {
                            ymc ymcVar = (ymc) X.get(i8);
                            anc a = ymcVar.a();
                            String concat = ag6.a0(str, str, 2131746125, Integer.valueOf(ymcVar.b())).concat(ymcVar.a ? " (" + ag6.M0(2131746124, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(pl.j0(a.g.size, false, false));
                                spannableStringBuilder.append(ag6.M0(2131746128, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                no2 no2Var = new no2(R.drawable.msg_mini_arrow_mediabold, 0);
                                no2Var.w = 90.0f;
                                float M5 = pl.M(1.0f);
                                no2Var.r = f2;
                                no2Var.s = M5;
                                no2Var.H = 0.85f;
                                spannableString.setSpan(no2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(pl.j0(a.g.size, false, false));
                            }
                            b8 c = s7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(si2Var, e97Var5, ymcVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i8++;
                            str = null;
                            f2 = 0.0f;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                v20 v20Var = photoViewer.G;
                if (v20Var != null && v20Var.getActionBarMenuOnItemClick() != null) {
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
                photoViewer.B(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new bwa(), false, true);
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
