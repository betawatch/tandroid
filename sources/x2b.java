// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x2b extends View implements tqb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final mn h;
    public float n;
    public w2b r;
    public rfc s;
    public final /* synthetic */ y2b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2b(y2b y2bVar, Context context, boolean z) {
        super(context);
        this.w = y2bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new mn(this, 0L, 320L, r53.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(hm.L(3.0f));
        paint.setColor(brb.v0(brb.h5, y2bVar.l1));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.d;
        this.n = this.h.e(false, arrayList.size());
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                break;
            }
            ((w2b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((w2b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            ((w2b) arrayList.get(i)).k.I();
            i++;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            ((w2b) arrayList.get(i)).k.K();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w2b w2bVar;
        rfc rfcVar;
        if (motionEvent.getAction() == 0) {
            w2b w2bVar2 = this.r;
            if (w2bVar2 != null) {
                w2bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((w2b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (w2b) arrayList.get(i);
                    break;
                }
                i++;
            }
            w2b w2bVar3 = this.r;
            if (w2bVar3 != null) {
                w2bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (w2bVar = this.r) != null && !w2bVar.p && w2bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (rfcVar = this.s) != null) {
                rfcVar.a(Long.valueOf(this.r.j));
            }
            w2b w2bVar4 = this.r;
            if (w2bVar4 != null) {
                w2bVar4.q.c(false);
            }
            this.r = null;
        }
        return this.r != null;
    }

    public void setMyPrivacy(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            w2b w2bVar = (w2b) arrayList.get(i);
            if (w2bVar.i) {
                w2bVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(rfc rfcVar) {
        this.s = rfcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [mn] */
    /* JADX WARN: Type inference failed for: r11v4, types: [mn] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.graphics.Typeface] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [w2b] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, w2b] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, w2b] */
    /* JADX WARN: Type inference failed for: r9v9, types: [w2b] */
    public void setSenders(ArrayList<t2b> arrayList) {
        ArrayList arrayList2;
        do2[] do2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<t2b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            do2VarArr = null;
            t2b t2bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            w2b w2bVar = (w2b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                t2b t2bVar2 = arrayList3.get(i2);
                boolean z = t2bVar2.b;
                if ((z && w2bVar.i) || (!w2bVar.i && !z && t2bVar2.c == w2bVar.j)) {
                    t2bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (t2bVar == null) {
                w2bVar.k.K();
                arrayList2.remove(i);
                i--;
                w2bVar.a = -1;
                r7.add(w2bVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            t2b t2bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                w2b w2bVar2 = (w2b) arrayList2.get(i4);
                if (!w2bVar2.i) {
                    if (!t2bVar3.b && w2bVar2.j == t2bVar3.c) {
                        r9 = (w2b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (t2bVar3.b) {
                        r9 = (w2b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = do2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    w2b w2bVar3 = (w2b) r7.get(i5);
                    if (!w2bVar3.i) {
                        if (!t2bVar3.b && w2bVar3.j == t2bVar3.c) {
                            r9 = (w2b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (t2bVar3.b) {
                            r9 = (w2b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (r9 != null) {
                    r7.remove(r9);
                    r9.k.I();
                    arrayList2.add(r9);
                }
            }
            if (r9 == null) {
                r9 = new w2b(this, t2bVar3.b, t2bVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            x2b x2bVar = r9.w;
            y2b y2bVar = x2bVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = t2bVar3.d;
            Paint paint = r9.h;
            r9.o = new qnb(h2b.U0("⭐️".concat(nd6.E(j, ',')), 0.85f, do2VarArr), 12.0f, hm.n1("fonts/num.otf"));
            boolean z2 = x2bVar.c;
            int i6 = y2bVar.m1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(16.0f), new int[]{xh5.b(i6, i7, 4), xh5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = co2.f(0.5f, xh5.b(i6, i7, 4), xh5.b(i6, i7, 3));
                paint.setShader(r9.f);
            } else {
                paint.setShader(null);
                r9.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = r9.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(r9.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                r9.v = i8;
                r9.u = new qnb(String.valueOf(i8), 10.0f, hm.n1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = x2bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = x2bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.h5, y2bVar.l1), mode));
                }
            }
            if (t2bVar3.b) {
                r9.b(this.w.y1);
            } else {
                boolean z3 = t2bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = nd6.M0(2131744673, null);
                    } else {
                        r2 = null;
                        s = fh3.s(r9.j);
                    }
                    r9.n = new qnb(s, 12.0f, r2);
                    x2bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    do2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            do2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // tqb
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = brb.v0(brb.h5, this.w.l1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                w2b w2bVar = (w2b) arrayList.get(i);
                if (w2bVar != null && (drawable = w2bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        w2bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
