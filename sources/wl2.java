// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wl2 extends FrameLayout implements tue {
    public final wue a;
    public final wf0 b;
    public final TextView c;
    public final TextView d;
    public boolean e;
    public boolean f;
    public Drawable h;
    public ShapeDrawable n;
    public int r;

    public wl2(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        setWillNotDraw(false);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(8.0f));
        addView(wf0Var, g2i.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, g2i.d(-1, -1.0f, ws7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
        linearLayout.addView(textView, g2i.o(-1, 20));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, g2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 18));
        updateColors();
    }

    public static String b(wud wudVar, String str) {
        ArrayList<vud> arrayList = wudVar.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            vud vudVar = arrayList.get(i);
            i++;
            vud vudVar2 = vudVar;
            if (TextUtils.equals(vudVar2.trait_type, str)) {
                return vudVar2.value;
            }
        }
        return null;
    }

    public static tq5 c(wud wudVar, boolean z) {
        ocd ocdVar;
        if ((!z || (ocdVar = wudVar.image_small) == null) && (ocdVar = wudVar.image) == null) {
            ocdVar = wudVar.image_small;
        }
        if (ocdVar == null) {
            return null;
        }
        return tq5.p(o6g.c(ocdVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGrid(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        FrameLayout.LayoutParams d = z ? g2i.d(-1, -1.0f, ws7.D1, 3.33f, 4.0f, 3.33f, 4.0f) : g2i.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f);
        wf0 wf0Var = this.b;
        wf0Var.setLayoutParams(d);
        wf0Var.setRoundRadius(pm.M(z ? 11.0f : 8.0f));
        ((View) this.c.getParent()).setVisibility(z ? 8 : 0);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.t6));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0;
        super.onDraw(canvas);
        if (this.h != null && this.n != null && (u0 = ave.u0(ave.s6, this.a)) != this.r) {
            this.r = u0;
            this.h.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            ave.B1(ave.q1(0.1f, u0), this.n);
            wf0 wf0Var = this.b;
            if (wf0Var != null) {
                wf0Var.invalidate();
            }
        }
        if (this.e) {
            canvas.drawRect(rf6.a0 ? 0.0f : pm.M(71.0f), getHeight() - 1, getWidth() - (rf6.a0 ? pm.M(71.0f) : 0), getHeight(), ave.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(!this.f ? pm.M(58.0f) : View.MeasureSpec.getMode(i2) == 1073741824 ? View.MeasureSpec.getSize(i2) : Math.max(pm.M(112.0f), yl2.g(this)), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        setBackgroundColor(0);
        int i = ave.A6;
        wue wueVar = this.a;
        this.c.setTextColor(ave.u0(i, wueVar));
        this.d.setTextColor(ave.u0(ave.t6, wueVar));
    }
}
