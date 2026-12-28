// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wye extends FrameLayout {
    public final ImageView a;
    public final vy0 b;
    public final oje c;
    public final TextView d;
    public final uye e;
    public final View f;
    public final View h;
    public final /* synthetic */ yye n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wye(yye yyeVar, Context context) {
        super(context);
        this.n = yyeVar;
        View view = new View(context);
        this.f = view;
        int i = aje.b5;
        wie wieVar = yyeVar.K0;
        String str = yyeVar.s1;
        cke.h(i, wieVar, view);
        addView(view, nqh.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = aje.d5;
        wie wieVar2 = yyeVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView, i2, wieVar2, mode);
        int i3 = aje.c6;
        final byte b = 1;
        wu9 d0 = aje.d0(aje.u0(i3, yyeVar.K0), 1, -1);
        yje M = cke.M(i3);
        wie wieVar3 = yyeVar.K0;
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, wieVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: tye
            public final /* synthetic */ wye b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                wye wyeVar = this.b;
                switch (b3) {
                    case 0:
                        wyeVar.n.dismiss();
                        break;
                    default:
                        uye uyeVar = wyeVar.e;
                        vye vyeVar = new vye(wyeVar.getContext(), null);
                        Drawable mutate = wyeVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = aje.A8;
                        yye yyeVar2 = wyeVar.n;
                        cke.x(wyeVar, mutate, i4, yyeVar2.K0, PorterDuff.Mode.MULTIPLY);
                        vyeVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = i0f.S;
                        ArrayList arrayList = new ArrayList(ki6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            hi6 hi6Var = (hi6) arrayList.get(i5);
                            if (hi6Var == null || (((str2 = hi6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(hi6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new h66(ki6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            hi6 hi6Var2 = (hi6) arrayList.get(i6);
                            if (!hi6Var2.f.equals(yyeVar2.s1) && "remote".equals(hi6Var2.d)) {
                                TextUtils.equals(yyeVar2.t1, hi6Var2.f);
                                a8 a8Var = new a8(2, yyeVar2.K0, wyeVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(yye.B0(yye.G0(hi6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(yyeVar2.t1, hi6Var2.f));
                                a8Var.setOnClickListener(new k35(wyeVar, runnableArr, hi6Var2, (byte) 24));
                                vyeVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(vyeVar, -2, -2);
                        runnableArr[0] = new vp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        uyeVar.getLocationInWindow(iArr);
                        Point point = nm.q;
                        vyeVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = vyeVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(yyeVar2.b, 51, iArr[0] - nm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? nm.M(8.0f) + (i7 - measuredHeight) : (uyeVar.getMeasuredHeight() + i7) - nm.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, nqh.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        vy0 vy0Var = new vy0((byte) 8, context, this);
        this.b = vy0Var;
        cke.X(vy0Var, i2, yyeVar.K0);
        vy0Var.setTextSize(1, 20.0f);
        vy0Var.setTypeface(nm.o());
        vy0Var.setText(ki6.M0(2131753720, null));
        vy0Var.setPivotX(0.0f);
        vy0Var.setPivotY(0.0f);
        addView(vy0Var, nqh.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        oje ojeVar = new oje((byte) 22, context, this);
        this.c = ojeVar;
        if (ki6.a0) {
            ojeVar.setGravity(5);
        }
        ojeVar.setPivotX(0.0f);
        ojeVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            cke.X(textView, aje.yj, yyeVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(yye.B0(yye.G0(str, null, null)));
            textView.setPadding(0, nm.M(2.0f), 0, nm.M(2.0f));
        }
        ImageView l = rh4.l(context, R.drawable.search_arrow);
        int i4 = aje.yj;
        cke.s(l, i4, yyeVar.K0, mode);
        if (ki6.a0) {
            l.setScaleX(-1.0f);
        }
        uye uyeVar = new uye(this, context);
        this.e = uyeVar;
        if (ki6.a0) {
            uyeVar.setGravity(5);
        }
        uyeVar.b(0.25f, 350L, h63.h);
        cke.U(uyeVar, i4, yyeVar.K0);
        uyeVar.setTextSize(nm.M(14.0f));
        uyeVar.setText(yye.B0(yye.G0(yyeVar.t1, null, null)));
        uyeVar.setPadding(nm.M(4.0f), nm.M(2.0f), nm.M(4.0f), nm.M(2.0f));
        uyeVar.setOnClickListener(new View.OnClickListener(this) { // from class: tye
            public final /* synthetic */ wye b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                wye wyeVar = this.b;
                switch (b3) {
                    case 0:
                        wyeVar.n.dismiss();
                        break;
                    default:
                        uye uyeVar2 = wyeVar.e;
                        vye vyeVar = new vye(wyeVar.getContext(), null);
                        Drawable mutate = wyeVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = aje.A8;
                        yye yyeVar2 = wyeVar.n;
                        cke.x(wyeVar, mutate, i42, yyeVar2.K0, PorterDuff.Mode.MULTIPLY);
                        vyeVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = i0f.S;
                        ArrayList arrayList = new ArrayList(ki6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            hi6 hi6Var = (hi6) arrayList.get(i5);
                            if (hi6Var == null || (((str2 = hi6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(hi6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new h66(ki6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            hi6 hi6Var2 = (hi6) arrayList.get(i6);
                            if (!hi6Var2.f.equals(yyeVar2.s1) && "remote".equals(hi6Var2.d)) {
                                TextUtils.equals(yyeVar2.t1, hi6Var2.f);
                                a8 a8Var = new a8(2, yyeVar2.K0, wyeVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(yye.B0(yye.G0(hi6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(yyeVar2.t1, hi6Var2.f));
                                a8Var.setOnClickListener(new k35(wyeVar, runnableArr, hi6Var2, (byte) 24));
                                vyeVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(vyeVar, -2, -2);
                        runnableArr[0] = new vp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        uyeVar2.getLocationInWindow(iArr);
                        Point point = nm.q;
                        vyeVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = vyeVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(yyeVar2.b, 51, iArr[0] - nm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? nm.M(8.0f) + (i7 - measuredHeight) : (uyeVar2.getMeasuredHeight() + i7) - nm.M(8.0f));
                        break;
                }
            }
        });
        boolean z = ki6.a0;
        TextView textView2 = this.d;
        if (z) {
            ojeVar.addView(uyeVar, nqh.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                ojeVar.addView(l, nqh.t(-2, -2, 16, 0, 1, 0, 0));
                ojeVar.addView(this.d, nqh.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                ojeVar.addView(textView2, nqh.t(-2, -2, 16, 0, 0, 4, 0));
                ojeVar.addView(l, nqh.t(-2, -2, 16, 0, 1, 0, 0));
            }
            ojeVar.addView(uyeVar, nqh.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(ojeVar, nqh.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        cke.h(aje.P5, yyeVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, nqh.d(-1, nm.i1() / nm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = trh.a((f - nm.m) / nm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.F0()) {
            a = 1.0f;
        }
        float interpolation = h63.g.getInterpolation(a);
        float V1 = nm.V1(0.85f, 1.0f, interpolation);
        vy0 vy0Var = this.b;
        vy0Var.setScaleX(V1);
        vy0Var.setScaleY(nm.V1(0.85f, 1.0f, interpolation));
        vy0Var.setTranslationY(nm.V1(nm.O(-12.0f), 0.0f, interpolation));
        boolean z = ki6.a0;
        oje ojeVar = this.c;
        if (!z) {
            vy0Var.setTranslationX(nm.V1(nm.O(50.0f), 0.0f, interpolation));
            ojeVar.setTranslationX(nm.V1(nm.O(50.0f), 0.0f, interpolation));
        }
        ojeVar.setTranslationY(nm.V1(nm.O(-22.0f), 0.0f, interpolation));
        float V12 = nm.V1(0.0f, nm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(V12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float V13 = nm.V1(0.0f, nm.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(V13);
        view.setAlpha(f2);
    }
}
