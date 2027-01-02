// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class w23 extends FrameLayout {
    public final a33 H;
    public boolean I;
    public final u8b a;
    public ic8 b;
    public final un c;
    public final un d;
    public final v23 e;
    public final FrameLayout f;
    public final o23 h;
    public final z23 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public w23(Context context, u8b u8bVar) {
        super(context);
        this.s = 0.0f;
        final byte b = 2;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.H = new a33();
        this.a = u8bVar;
        v23 v23Var = new v23(this, context);
        this.e = v23Var;
        q33 q33Var = q33.h;
        this.c = new un(v23Var, 0L, 320L, q33Var);
        this.d = new un(v23Var, 0L, 320L, q33Var);
        final byte b2 = 1;
        o23 o23Var = new o23(this, context, b2);
        this.h = o23Var;
        o23Var.setListener(new mm9((Object) this, (byte) 28));
        addView(o23Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        z23 z23Var = new z23(context);
        this.n = z23Var;
        z23Var.setListener(new p23(this, b2));
        frameLayout.addView(z23Var, f2i.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, f2i.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        sr2.s(textView, 1, 14.0f);
        final byte b3 = 0;
        textView.setBackground(eve.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(md6.M0(2131752532, null));
        textView.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        frameLayout2.addView(textView, f2i.e(-2, -1, jq7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: u23
            public final /* synthetic */ w23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                w23 w23Var = this.b;
                switch (b4) {
                    case 0:
                        ((r8b) w23Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        w23Var.h.l(true);
                        z23 z23Var2 = w23Var.n;
                        z23Var2.setRotated(false);
                        z23Var2.setMirrored(false);
                        z23Var2.b(0.0f);
                        break;
                    default:
                        ic8 ic8Var = w23Var.b;
                        if (ic8Var != null) {
                            ic8Var.M0 = new op6();
                            w23Var.h.a(w23Var.b.M0);
                            ic8 ic8Var2 = w23Var.b;
                            ic8Var2.M0.z = ic8Var2.getOrientation();
                            w23Var.b.k();
                            w23Var.b.requestLayout();
                            w23Var.b.E0.requestLayout();
                            w23Var.b.E0.invalidate();
                            w23Var.b.E0.post(new w82(w23Var, (byte) 25));
                        }
                        ((r8b) w23Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setBackground(eve.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(md6.M0(2131751619, null));
        textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        frameLayout2.addView(textView2, f2i.e(-2, -1, jq7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: u23
            public final /* synthetic */ w23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                w23 w23Var = this.b;
                switch (b4) {
                    case 0:
                        ((r8b) w23Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        w23Var.h.l(true);
                        z23 z23Var2 = w23Var.n;
                        z23Var2.setRotated(false);
                        z23Var2.setMirrored(false);
                        z23Var2.b(0.0f);
                        break;
                    default:
                        ic8 ic8Var = w23Var.b;
                        if (ic8Var != null) {
                            ic8Var.M0 = new op6();
                            w23Var.h.a(w23Var.b.M0);
                            ic8 ic8Var2 = w23Var.b;
                            ic8Var2.M0.z = ic8Var2.getOrientation();
                            w23Var.b.k();
                            w23Var.b.requestLayout();
                            w23Var.b.E0.requestLayout();
                            w23Var.b.E0.invalidate();
                            w23Var.b.E0.post(new w82(w23Var, (byte) 25));
                        }
                        ((r8b) w23Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.o());
        textView3.setBackground(eve.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(md6.M0(2131744067, null));
        textView3.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        frameLayout2.addView(textView3, f2i.e(-2, -1, jq7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: u23
            public final /* synthetic */ w23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                w23 w23Var = this.b;
                switch (b4) {
                    case 0:
                        ((r8b) w23Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        w23Var.h.l(true);
                        z23 z23Var2 = w23Var.n;
                        z23Var2.setRotated(false);
                        z23Var2.setMirrored(false);
                        z23Var2.b(0.0f);
                        break;
                    default:
                        ic8 ic8Var = w23Var.b;
                        if (ic8Var != null) {
                            ic8Var.M0 = new op6();
                            w23Var.h.a(w23Var.b.M0);
                            ic8 ic8Var2 = w23Var.b;
                            ic8Var2.M0.z = ic8Var2.getOrientation();
                            w23Var.b.k();
                            w23Var.b.requestLayout();
                            w23Var.b.E0.requestLayout();
                            w23Var.b.E0.invalidate();
                            w23Var.b.E0.post(new w82(w23Var, (byte) 25));
                        }
                        ((r8b) w23Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        new LinearLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        ic8 ic8Var = this.b;
        if (ic8Var == null) {
            return 1;
        }
        return (ic8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentWidth() : this.b.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        ic8 ic8Var = this.b;
        if (ic8Var == null) {
            return 1;
        }
        return (ic8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentHeight() : this.b.getContentWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getAppearProgress() {
        return this.s;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float M = pm.M(52.0f);
        o23 o23Var = this.h;
        o23Var.setTopPadding(M);
        o23Var.setBottomPadding(pm.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(ic8 ic8Var) {
        if (ic8Var == null) {
            return;
        }
        this.b = ic8Var;
        setVisibility(0);
        this.I = false;
        o23 o23Var = this.h;
        o23Var.N = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        ic8Var.getLocationOnScreen(this.y);
        op6 op6Var = ic8Var.M0;
        if (op6Var == null) {
            op6Var = null;
        }
        o23Var.p(ic8Var.getOrientation(), this.H, op6Var);
        float rotation = o23Var.getRotation();
        z23 z23Var = this.n;
        z23Var.setRotation(rotation);
        un unVar = this.c;
        if (op6Var != null) {
            z23Var.b(op6Var.d);
            z23Var.setRotated(op6Var.k != 0);
            z23Var.setMirrored(op6Var.l);
            unVar.g(op6Var.l, false);
        } else {
            z23Var.b(0.0f);
            z23Var.setRotated(false);
            z23Var.setMirrored(false);
            unVar.getClass();
            unVar.f(false, 0.0f);
        }
        o23Var.r(false);
        v23 v23Var = this.e;
        v23Var.setVisibility(0);
        v23Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        o23 o23Var = this.h;
        CropAreaView cropAreaView = o23Var.a;
        CropAreaView cropAreaView2 = o23Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
