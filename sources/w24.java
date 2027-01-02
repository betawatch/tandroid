// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w24 extends LinearLayout implements xue {
    public final ave a;
    public final FrameLayout[] b;
    public final vf0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public xjf n;
    public zef r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {R.raw.topics_tabs, R.raw.topics_list, R.raw.topics_sidebar};
    public static final int[] H = {2131743336, 2131743337, 2131743333};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public w24(Context context, ave aveVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new vf0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = aveVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            bai.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new v0(this, i3, (byte) 6));
            addView(frameLayout, f2i.p(r5, i2, 1.0f, jq7.D1));
            this.b[i3] = frameLayout;
            vf0 vf0Var = new vf0(context);
            vf0Var.setImageDrawable(new n39(y[i3], pm.M(160.0f), pm.M(160.0f)));
            frameLayout.addView(vf0Var, f2i.d(jq7.p2, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = vf0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = wdi.b(context, 14.0f, eve.t6, true, null);
            int[] iArr = H;
            b.setText(md6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(pm.M(10.0f), r5, pm.M(10.0f), r5);
            frameLayout2.addView(b, f2i.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(pm.M(10.0f), r5, pm.M(10.0f), r5);
            int M = pm.M(13.0f);
            int i4 = eve.xi;
            ShapeDrawable Z = eve.Z(M, eve.u0(i4, aveVar));
            bwe M2 = fwe.M(i4);
            frameLayout3.setBackground(Z);
            fwe.j(frameLayout3, Z, M2, null, aveVar);
            frameLayout2.addView(frameLayout3, f2i.e(-2, 26, 17));
            TextView b2 = wdi.b(context, 14.0f, eve.a6, true, null);
            b2.setText(md6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, f2i.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, f2i.e(-2, 26, 49));
            this.d[i3] = frameLayout2;
            this.e[i3] = frameLayout3;
            i3++;
            i = 3;
            i2 = -1;
            r5 = 0;
        }
        boolean z = r5;
        b(z ? 1 : 0, z);
    }

    public final void a() {
        for (int i = 0; i < 3; i++) {
            int i2 = eve.w6;
            ave aveVar = this.a;
            int f = im2.f(this.f[i], eve.u0(i2, aveVar), eve.u0(eve.xi, aveVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                vf0[] vf0VarArr = this.c;
                vf0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                vf0VarArr[i].invalidate();
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.w6));
    }

    /* JADX WARN: Type inference failed for: r9v6, types: [float[], java.io.Serializable] */
    public final void b(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.w = null;
            }
            byte b = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= 3) {
                    break;
                }
                float f = i2 != i ? 0.0f : 1.0f;
                FrameLayout[] frameLayoutArr = this.e;
                if (z) {
                    qm8.u(frameLayoutArr[i2].animate().scaleX(f).scaleY(f).alpha(f), q33.h, 320L);
                } else {
                    frameLayoutArr[i2].animate().cancel();
                    frameLayoutArr[i2].setScaleX(f);
                    frameLayoutArr[i2].setScaleY(f);
                    frameLayoutArr[i2].setAlpha(f);
                }
                i2++;
            }
            float[] fArr = this.f;
            if (z) {
                ?? r9 = (float[]) fArr.clone();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new u24(this, (Serializable) r9, i, b));
                this.w.addListener(new ve2(this, (byte) 23));
                this.w.setInterpolator(q33.h);
                this.w.setDuration(320L);
                this.w.start();
            } else {
                int i3 = 0;
                while (i3 < 3) {
                    fArr[i3] = i3 == i ? 1.0f : 0.0f;
                    i3++;
                }
                a();
            }
            n39 x = this.c[i].getImageReceiver().x();
            if (x != null) {
                if (x.p() > 0.8f) {
                    x.P(false, 0.0f);
                }
                x.D(true);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int max = Math.max(pm.M(48.0f), Math.min(pm.M(160.0f), (int) (((((size - getPaddingLeft()) - getPaddingRight()) / 3) - pm.M(8.0f)) / 0.61f)));
        if (max != this.x) {
            this.x = max;
            for (int i3 = 0; i3 < 3; i3++) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c[i3].getLayoutParams();
                layoutParams.height = max;
                layoutParams.width = max;
                ((FrameLayout.LayoutParams) this.d[i3].getLayoutParams()).topMargin = pm.M(22.0f) + max;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(66.0f) + max, TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        try {
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
