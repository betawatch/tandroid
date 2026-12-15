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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ydc extends FrameLayout {
    public final ImageView a;
    public final ny0 b;
    public final uyb c;
    public final TextView d;
    public final wdc e;
    public final View f;
    public final View h;
    public final /* synthetic */ bec n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydc(bec becVar, Context context) {
        super(context);
        this.n = becVar;
        View view = new View(context);
        this.f = view;
        int i = gyb.b5;
        cyb cybVar = becVar.H0;
        String str = becVar.p1;
        izb.h(i, cybVar, view);
        addView(view, l3f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = gyb.d5;
        cyb cybVar2 = becVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.s(imageView, i2, cybVar2, mode);
        int i3 = gyb.c6;
        final byte b = 1;
        zv9 c0 = gyb.c0(gyb.u0(i3, becVar.H0), 1, -1);
        ezb M = izb.M(i3);
        cyb cybVar3 = becVar.H0;
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, cybVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: vdc
            public final /* synthetic */ ydc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                ydc ydcVar = this.b;
                switch (b3) {
                    case 0:
                        ydcVar.n.dismiss();
                        break;
                    default:
                        wdc wdcVar = ydcVar.e;
                        xdc xdcVar = new xdc(ydcVar.getContext(), null);
                        Drawable mutate = ydcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = gyb.A8;
                        bec becVar2 = ydcVar.n;
                        izb.x(ydcVar, mutate, i4, becVar2.H0, PorterDuff.Mode.MULTIPLY);
                        xdcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = lfc.O;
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
                        Collections.sort(arrayList, new a66(ki6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            hi6 hi6Var2 = (hi6) arrayList.get(i6);
                            if (!hi6Var2.f.equals(becVar2.p1) && "remote".equals(hi6Var2.d)) {
                                TextUtils.equals(becVar2.q1, hi6Var2.f);
                                c8 c8Var = new c8(2, becVar2.H0, ydcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(bec.A0(bec.F0(hi6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(becVar2.q1, hi6Var2.f));
                                c8Var.setOnClickListener(new wx4(ydcVar, runnableArr, hi6Var2, (byte) 25));
                                xdcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(xdcVar, -2, -2);
                        runnableArr[0] = new tp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        wdcVar.getLocationInWindow(iArr);
                        Point point = bm.q;
                        xdcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = xdcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(becVar2.b, 51, iArr[0] - bm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? bm.M(8.0f) + (i7 - measuredHeight) : (wdcVar.getMeasuredHeight() + i7) - bm.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, l3f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ny0 ny0Var = new ny0((byte) 8, context, this);
        this.b = ny0Var;
        izb.X(ny0Var, i2, becVar.H0);
        ny0Var.setTextSize(1, 20.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setText(ki6.M0(2131753752, null));
        ny0Var.setPivotX(0.0f);
        ny0Var.setPivotY(0.0f);
        addView(ny0Var, l3f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        uyb uybVar = new uyb((byte) 20, context, this);
        this.c = uybVar;
        if (ki6.a0) {
            uybVar.setGravity(5);
        }
        uybVar.setPivotX(0.0f);
        uybVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            izb.X(textView, gyb.yj, becVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(bec.A0(bec.F0(str, null, null, false)));
            textView.setPadding(0, bm.M(2.0f), 0, bm.M(2.0f));
        }
        ImageView k = jo4.k(context, R.drawable.search_arrow);
        int i4 = gyb.yj;
        izb.s(k, i4, becVar.H0, mode);
        if (ki6.a0) {
            k.setScaleX(-1.0f);
        }
        wdc wdcVar = new wdc(this, context);
        this.e = wdcVar;
        if (ki6.a0) {
            wdcVar.setGravity(5);
        }
        wdcVar.b(0.25f, 350L, f73.h);
        izb.U(wdcVar, i4, becVar.H0);
        wdcVar.setTextSize(bm.M(14.0f));
        wdcVar.setText(bec.A0(bec.F0(becVar.q1, null, null, false)));
        wdcVar.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        wdcVar.setOnClickListener(new View.OnClickListener(this) { // from class: vdc
            public final /* synthetic */ ydc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                ydc ydcVar = this.b;
                switch (b3) {
                    case 0:
                        ydcVar.n.dismiss();
                        break;
                    default:
                        wdc wdcVar2 = ydcVar.e;
                        xdc xdcVar = new xdc(ydcVar.getContext(), null);
                        Drawable mutate = ydcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = gyb.A8;
                        bec becVar2 = ydcVar.n;
                        izb.x(ydcVar, mutate, i42, becVar2.H0, PorterDuff.Mode.MULTIPLY);
                        xdcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = lfc.O;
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
                        Collections.sort(arrayList, new a66(ki6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            hi6 hi6Var2 = (hi6) arrayList.get(i6);
                            if (!hi6Var2.f.equals(becVar2.p1) && "remote".equals(hi6Var2.d)) {
                                TextUtils.equals(becVar2.q1, hi6Var2.f);
                                c8 c8Var = new c8(2, becVar2.H0, ydcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(bec.A0(bec.F0(hi6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(becVar2.q1, hi6Var2.f));
                                c8Var.setOnClickListener(new wx4(ydcVar, runnableArr, hi6Var2, (byte) 25));
                                xdcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(xdcVar, -2, -2);
                        runnableArr[0] = new tp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        wdcVar2.getLocationInWindow(iArr);
                        Point point = bm.q;
                        xdcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = xdcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(becVar2.b, 51, iArr[0] - bm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? bm.M(8.0f) + (i7 - measuredHeight) : (wdcVar2.getMeasuredHeight() + i7) - bm.M(8.0f));
                        break;
                }
            }
        });
        boolean z = ki6.a0;
        TextView textView2 = this.d;
        if (z) {
            uybVar.addView(wdcVar, l3f.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                uybVar.addView(k, l3f.t(-2, -2, 16, 0, 1, 0, 0));
                uybVar.addView(this.d, l3f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                uybVar.addView(textView2, l3f.t(-2, -2, 16, 0, 0, 4, 0));
                uybVar.addView(k, l3f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            uybVar.addView(wdcVar, l3f.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(uybVar, l3f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        izb.h(gyb.P5, becVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, l3f.d(-1, bm.h1() / bm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = q4f.a((f - bm.m) / bm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = f73.g.getInterpolation(a);
        float U1 = bm.U1(0.85f, 1.0f, interpolation);
        ny0 ny0Var = this.b;
        ny0Var.setScaleX(U1);
        ny0Var.setScaleY(bm.U1(0.85f, 1.0f, interpolation));
        ny0Var.setTranslationY(bm.U1(bm.O(-12.0f), 0.0f, interpolation));
        boolean z = ki6.a0;
        uyb uybVar = this.c;
        if (!z) {
            ny0Var.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
            uybVar.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
        }
        uybVar.setTranslationY(bm.U1(bm.O(-22.0f), 0.0f, interpolation));
        float U12 = bm.U1(0.0f, bm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(U12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float U13 = bm.U1(0.0f, bm.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(U13);
        view.setAlpha(f2);
    }
}
