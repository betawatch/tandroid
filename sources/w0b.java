// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w0b extends FrameLayout implements qb4, xxb {
    public final ayb a;
    public final FrameLayout b;
    public final h35 c;
    public final mf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final on0 r;
    public boolean s;
    public u0b w;

    public w0b(Context context, ayb aybVar) {
        super(context);
        this.r = new on0(0, this, f73.h, 320L, false);
        this.a = aybVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        h35 h35Var = new h35(aybVar, frameLayout, true);
        this.c = h35Var;
        frameLayout.setBackground(h35Var);
        h35Var.x = true;
        addView(frameLayout, j3f.e(-1, -1, sv7.D1));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.getImageReceiver().M(0);
        addView(mf0Var, j3f.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, j3f.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(bm.M(5.0f), bm.M(1.0f), bm.M(5.0f), bm.M(1.0f));
        textView2.setBackground(eyb.Y(bm.M(10.0f), 285212671));
        addView(textView2, j3f.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        h35 h35Var = this.c;
        h35Var.C = null;
        Integer num = this.h;
        on0 on0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = eyb.s(eyb.v0(null, eyb.X5, false), eyb.p1(bm.U1(0.15f, 1.0f, on0Var.e), this.h.intValue()));
            h35Var.C = this.h;
            this.b.invalidate();
            textView.setTextColor(hp2.f(on0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = eyb.X5;
            int v0 = eyb.v0(null, i, false);
            int i2 = eyb.A6;
            int f2 = hp2.f(on0Var.e, hp2.f(0.05f, v0, eyb.v0(null, i2, false)), eyb.v0(null, eyb.xi, false));
            textView.setTextColor(hp2.f(on0Var.e, hp2.f(0.5f, eyb.v0(null, i, false), eyb.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = hp2.f(0.5f, hp2.o(this.w.a.center_color, sv7.d4), hp2.o(this.w.a.pattern_color, sv7.d4));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (eyb.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        mf0 mf0Var = this.d;
        if (document == null) {
            mf0Var.c();
            this.n = null;
            return;
        }
        if (this.n == document) {
            return;
        }
        this.n = document;
        TLRPC.PhotoSize x = xf4.x(document.thumbs, bm.M(100.0f), false, null, false);
        lqb f = ls3.f(document, eyb.U6, 0.3f, null);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("_");
        sb.append(i);
        sb.append(z ? "_nolimit_pcache" : "");
        String sb2 = sb.toString();
        mf0Var.setLayoutParams(j3f.d(i, i, 49, 0.0f, r0 + 17, 0.0f, (80 - i) / 2));
        mf0Var.k(tt5.b(document), sb2, tt5.c(x, document), sb2, f, obj);
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        a();
    }

    @Override // xxb
    public final void updateColors() {
        u0b u0bVar;
        try {
            if (this.f == null || this.b == null || this.c == null) {
                return;
            }
            if (this.h == null && !this.s && ((u0bVar = this.w) == null || u0bVar.a == null)) {
                return;
            }
            a();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
