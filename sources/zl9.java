// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class zl9 {
    public final tm9 a;
    public final hvb b;
    public final yl9 c;
    public boolean d;

    public zl9(Context context, hvb hvbVar, yl9 yl9Var) {
        this.b = hvbVar;
        this.c = yl9Var;
        tm9 tm9Var = new tm9(context, hvbVar);
        this.a = tm9Var;
        tm9Var.setPadding(pl.M(2.0f), pl.M(4.0f), pl.M(2.0f), pl.M(2.0f));
        tm9Var.setAllowNewlines(false);
        tm9Var.setInputType(147457);
        tm9Var.setGravity(8388659);
        tm9Var.setTextSize(1, Math.max(8, tla.R0 - 2));
        tm9Var.setHint(ag6.M0(2131754447, null));
        tm9Var.setListener(new cq4(this, yl9Var, false, (byte) 24));
        tm9Var.setDelegate(new ue8((Object) this, (Object) yl9Var, (byte) 22));
        a();
    }

    public static void d(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption == null) {
                pageCaption = new TL_iv.PageCaption();
                pageBlock.caption = pageCaption;
            }
            if (pageCaption.text == null) {
                pageCaption.text = new TL_iv.textEmpty();
            }
            TL_iv.PageCaption pageCaption2 = pageBlock.caption;
            if (pageCaption2.credit == null) {
                pageCaption2.credit = new TL_iv.textEmpty();
            }
        }
    }

    public final void a() {
        tm9 tm9Var = this.a;
        tm9Var.updateColors();
        int i = lvb.G6;
        hvb hvbVar = this.b;
        lvb.v0(i, hvbVar);
        jwb.Y(tm9Var, jwb.K(0.5f, i), hvbVar);
        fwb K = jwb.K(0.35f, i);
        jwb.n(tm9Var, 1, K.a, -1, 2, K.d, hvbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        kl0 a1 = this.c.a1();
        if (a1 == null || (pageBlock = a1.b) == null) {
            return;
        }
        d(pageBlock);
        TL_iv.RichText richText = a1.b.caption.text;
        String l = bt9.l(richText);
        tm9 tm9Var = this.a;
        if (String.valueOf(tm9Var.getText()).equals(l)) {
            return;
        }
        tm9Var.setTextSilently(bt9.r(richText, null, true));
        tm9Var.f();
    }

    public final void c(Canvas canvas) {
        yl9 yl9Var = this.c;
        mtb F0 = yl9Var.F0();
        if (F0 != null) {
            if (this.a.getLayout() != null) {
                canvas.save();
                canvas.translate(r4.getPaddingLeft() + r4.getLeft(), r4.getPaddingTop() + r4.getTop());
                F0.Y(canvas, yl9Var.V0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        tm9 tm9Var = this.a;
        Layout layout = tm9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new xl9(this, layout, tm9Var.getPaddingLeft() + tm9Var.getLeft(), tm9Var.getPaddingTop() + tm9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        tm9 tm9Var = this.a;
        Layout layout = tm9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (tm9Var.getPaddingLeft() + tm9Var.getLeft());
        int paddingTop = i2 - (tm9Var.getPaddingTop() + tm9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = pl.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - pl.M(16.0f));
        tm9 tm9Var = this.a;
        tm9Var.layout(M, i4, max, tm9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (pl.M(16.0f) << 1)), TLObject.FLAG_30);
        tm9 tm9Var = this.a;
        tm9Var.measure(makeMeasureSpec, 0);
        return tm9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        kl0 a1 = this.c.a1();
        if (a1 == null || (pageBlock = a1.b) == null) {
            return;
        }
        d(pageBlock);
        a1.b.caption.text = bt9.f(this.a.getText());
    }
}
