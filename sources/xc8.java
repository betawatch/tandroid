// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xc8 extends FrameLayout {
    public int E;
    public int F;
    public gc8 G;
    public rm0 H;
    public rm0 I;
    public boolean J;
    private Path K;
    public int L;
    public final cv a;
    public final ob6 b;
    public final js c;
    public int d;
    public final gn e;
    public final ArrayList f;
    public jc8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public xc8(Context context, ayb aybVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = TLObject.FLAG_31;
        cv cvVar = new cv(this, context, aybVar, (byte) 29);
        this.a = cvVar;
        cvVar.setClipToPadding(false);
        cvVar.setClipChildren(false);
        cvVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        cvVar.setOverScrollMode(2);
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setItemAnimator(null);
        ob6 ob6Var = new ob6(0, false);
        this.b = ob6Var;
        cvVar.setLayoutManager(ob6Var);
        js jsVar = new js(this, (byte) 6);
        this.c = jsVar;
        cvVar.setAdapter(jsVar);
        cvVar.setOnItemClickListener(new al4(this, (byte) 18));
        addView(cvVar, j3f.e(-1, -1, sv7.D1));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new gn(cvVar, 0L, 320L, f73.h);
    }

    public final void a(int i, boolean z) {
        int i2 = this.d;
        this.d = i;
        if (!z) {
            this.e.e(true, i);
        }
        b(i2);
        if (i != i2) {
            b(i);
        }
        ArrayList arrayList = this.f;
        boolean isEmpty = arrayList.isEmpty();
        cv cvVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                cvVar.D0(j);
            } else {
                cvVar.A0(j);
            }
        }
        cvVar.invalidate();
    }

    public final void b(int i) {
        View m = this.b.m(i);
        if (m instanceof TextView) {
            ((TextView) m).setTextColor(i == this.d ? this.F : this.E);
            m.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bu3.g(this.H, 0, 0, getWidth(), getHeight());
        bu3.g(this.I, 0, 0, getWidth(), getHeight());
        (this.J ? this.I : this.H).draw(canvas);
        canvas.save();
        canvas.clipPath(this.K);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = bm.M(3.0f);
        this.K.rewind();
        float f = M;
        this.K.addRoundRect(f, f, i - M, i2 - M, bm.M(18.0f) - M, bm.M(18.0f) - M, Path.Direction.CW);
    }
}
