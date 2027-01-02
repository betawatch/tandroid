// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xc2 extends FrameLayout implements xue {
    public final ave a;
    public final ImageView b;
    public final nka c;
    public final nka d;
    public final nka e;
    public final wc2 f;
    public boolean h;
    public boolean n;

    public xc2(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, f2i.e(52, 46, 51));
        nka nkaVar = new nka(context);
        this.c = nkaVar;
        nkaVar.setTextSize(14);
        nkaVar.setTypeface(pm.o());
        addView(nkaVar, f2i.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        nka nkaVar2 = new nka(context);
        this.d = nkaVar2;
        nkaVar2.setTextSize(14);
        jq7.i(nkaVar2);
        addView(nkaVar2, f2i.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        nka nkaVar3 = new nka(context);
        this.e = nkaVar3;
        nkaVar3.setTextSize(14);
        nkaVar3.l(md6.M0(2131743623, null), false);
        nkaVar3.setAlpha(0.0f);
        addView(nkaVar3, f2i.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        wc2 wc2Var = new wc2(this, context, new wna());
        this.f = wc2Var;
        wc2Var.setRoundRadius(pm.M(6.0f));
        addView(wc2Var, f2i.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    private int getObjectTextColor() {
        ave aveVar = this.a;
        if (!eve.h1(aveVar) || (aveVar == null ? !eve.I.o() : !aveVar.a())) {
            return eve.u0(eve.Gl, aveVar);
        }
        int u0 = eve.u0(eve.A6, aveVar);
        int u02 = eve.u0(eve.Ge, aveVar);
        int p = im2.p(eve.u0(eve.De, aveVar), jq7.d4);
        double h = im2.h(p);
        double h2 = im2.h(u0) - h;
        return eve.q1(Math.min(1.0f, Math.max(h2 > 0.01d ? (float) Math.max(0.0d, Math.min(1.0d, (im2.h(im2.l(u02, p)) - h) / h2)) : 0.4f, 0.3f) * 1.4f), u0);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.ef));
        hashSet.add(Integer.valueOf(eve.gf));
        hashSet.add(Integer.valueOf(eve.Gl));
        hashSet.add(Integer.valueOf(eve.Rc));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.n) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // xue
    public final void updateColors() {
        ave aveVar = this.a;
        boolean h1 = eve.h1(aveVar);
        nka nkaVar = this.c;
        ImageView imageView = this.b;
        if (!h1 || (aveVar == null ? !eve.I.o() : !aveVar.a())) {
            imageView.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.ef, aveVar), PorterDuff.Mode.MULTIPLY));
            nkaVar.setTextColor(eve.u0(eve.gf, aveVar));
        } else {
            int u0 = eve.u0(eve.Je, aveVar) | (-16777216);
            imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            nkaVar.setTextColor(im2.f(0.28f, u0, -1));
        }
        int objectTextColor = getObjectTextColor();
        nka nkaVar2 = this.d;
        nkaVar2.setTextColor(objectTextColor);
        nkaVar2.setLinkTextColor(eve.u0(eve.Rc, aveVar));
        this.e.setTextColor(objectTextColor);
    }
}
