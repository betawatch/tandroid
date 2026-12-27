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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class yp2 extends FrameLayout implements hrd {
    public final krd a;
    public final vg0 b;
    public final TextView c;
    public final TextView d;
    public boolean e;
    public boolean f;
    public Drawable h;
    public ShapeDrawable n;
    public int r;

    public yp2(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        setWillNotDraw(false);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(8.0f));
        addView(vg0Var, tzg.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, tzg.d(-1, -1.0f, e38.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(an.r1("fonts/rmedium.ttf"));
        linearLayout.addView(textView, tzg.o(-1, 20));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 18));
        updateColors();
    }

    public static String b(TL_wallet.nftItem nftitem, String str) {
        ArrayList<uqc> arrayList = nftitem.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            uqc uqcVar = arrayList.get(i);
            i++;
            uqc uqcVar2 = uqcVar;
            if (TextUtils.equals(uqcVar2.trait_type, str)) {
                return uqcVar2.value;
            }
        }
        return null;
    }

    public static oz5 c(TL_wallet.nftItem nftitem, boolean z) {
        TLRPC.WebDocument webDocument;
        if ((!z || (webDocument = nftitem.image_small) == null) && (webDocument = nftitem.image) == null) {
            webDocument = nftitem.image_small;
        }
        if (webDocument == null) {
            return null;
        }
        return oz5.p(r4f.c(webDocument));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGrid(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        FrameLayout.LayoutParams d = z ? tzg.d(-1, -1.0f, e38.D1, 3.33f, 4.0f, 3.33f, 4.0f) : tzg.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f);
        vg0 vg0Var = this.b;
        vg0Var.setLayoutParams(d);
        vg0Var.setRoundRadius(an.M(z ? 11.0f : 8.0f));
        ((View) this.c.getParent()).setVisibility(z ? 8 : 0);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.t6));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0;
        super.onDraw(canvas);
        if (this.h != null && this.n != null && (u0 = ord.u0(ord.s6, this.a)) != this.r) {
            this.r = u0;
            this.h.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            ord.B1(ord.q1(0.1f, u0), this.n);
            vg0 vg0Var = this.b;
            if (vg0Var != null) {
                vg0Var.invalidate();
            }
        }
        if (this.e) {
            canvas.drawRect(qo6.a0 ? 0.0f : an.M(71.0f), getHeight() - 1, getWidth() - (qo6.a0 ? an.M(71.0f) : 0), getHeight(), ord.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(!this.f ? an.M(58.0f) : View.MeasureSpec.getMode(i2) == 1073741824 ? View.MeasureSpec.getSize(i2) : Math.max(an.M(112.0f), aq2.g(this)), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        setBackgroundColor(0);
        int i = ord.A6;
        krd krdVar = this.a;
        this.c.setTextColor(ord.u0(i, krdVar));
        this.d.setTextColor(ord.u0(ord.t6, krdVar));
    }
}
