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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class vbb extends View implements h0c {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final gn h;
    public float n;
    public ubb r;
    public cqc s;
    public final /* synthetic */ wbb w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vbb(wbb wbbVar, Context context, boolean z) {
        super(context);
        this.w = wbbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gn(this, 0L, 320L, a73.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(3.0f));
        paint.setColor(p0c.u0(p0c.b5, wbbVar.h1));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.d;
        this.n = this.h.f(false, arrayList.size());
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                break;
            }
            ((ubb) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ubb) arrayList.get(i2)).a(canvas);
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
            ((ubb) arrayList.get(i)).k.H();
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
            ((ubb) arrayList.get(i)).k.J();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ubb ubbVar;
        cqc cqcVar;
        if (motionEvent.getAction() == 0) {
            ubb ubbVar2 = this.r;
            if (ubbVar2 != null) {
                ubbVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((ubb) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (ubb) arrayList.get(i);
                    break;
                }
                i++;
            }
            ubb ubbVar3 = this.r;
            if (ubbVar3 != null) {
                ubbVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (ubbVar = this.r) != null && !ubbVar.p && ubbVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (cqcVar = this.s) != null) {
                cqcVar.a(Long.valueOf(this.r.j));
            }
            ubb ubbVar4 = this.r;
            if (ubbVar4 != null) {
                ubbVar4.q.c(false);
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
            ubb ubbVar = (ubb) arrayList.get(i);
            if (ubbVar.i) {
                ubbVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(cqc cqcVar) {
        this.s = cqcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [gn] */
    /* JADX WARN: Type inference failed for: r11v4, types: [gn] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [ubb] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, ubb] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, ubb] */
    /* JADX WARN: Type inference failed for: r9v9, types: [ubb] */
    public void setSenders(ArrayList<rbb> arrayList) {
        ArrayList arrayList2;
        gp2[] gp2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<rbb> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            gp2VarArr = null;
            rbb rbbVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            ubb ubbVar = (ubb) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                rbb rbbVar2 = arrayList3.get(i2);
                boolean z = rbbVar2.b;
                if ((z && ubbVar.i) || (!ubbVar.i && !z && rbbVar2.c == ubbVar.j)) {
                    rbbVar = arrayList3.get(i2);
                    break;
                }
            }
            if (rbbVar == null) {
                ubbVar.k.J();
                arrayList2.remove(i);
                i--;
                ubbVar.a = -1;
                r7.add(ubbVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            rbb rbbVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ubb ubbVar2 = (ubb) arrayList2.get(i4);
                if (!ubbVar2.i) {
                    if (!rbbVar3.b && ubbVar2.j == rbbVar3.c) {
                        r9 = (ubb) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (rbbVar3.b) {
                        r9 = (ubb) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = gp2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    ubb ubbVar3 = (ubb) r7.get(i5);
                    if (!ubbVar3.i) {
                        if (!rbbVar3.b && ubbVar3.j == rbbVar3.c) {
                            r9 = (ubb) r7.get(i5);
                            break;
                        }
                    } else {
                        if (rbbVar3.b) {
                            r9 = (ubb) r7.get(i5);
                            break;
                        }
                    }
                }
                if (r9 != null) {
                    r7.remove(r9);
                    r9.k.H();
                    arrayList2.add(r9);
                }
            }
            if (r9 == null) {
                r9 = new ubb(this, rbbVar3.b, rbbVar3.c);
                r9.d.f(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            vbb vbbVar = r9.w;
            wbb wbbVar = vbbVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = rbbVar3.d;
            Paint paint = r9.h;
            r9.o = new dxb(fbb.V0("⭐️".concat(wi6.E(j, ',')), 0.85f, gp2VarArr), 12.0f, bm.r1("fonts/num.otf"));
            boolean z2 = vbbVar.c;
            int i6 = wbbVar.i1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), new int[]{bn5.b(i6, i7, 4), bn5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = fp2.f(0.5f, bn5.b(i6, i7, 4), bn5.b(i6, i7, 3));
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
                r9.u = new dxb(String.valueOf(i8), 10.0f, bm.r1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = vbbVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = vbbVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.b5, wbbVar.h1), mode));
                }
            }
            if (rbbVar3.b) {
                r9.b(this.w.u1);
            } else {
                boolean z3 = rbbVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = wi6.M0(2131744529, null);
                    } else {
                        r2 = null;
                        s = qi3.s(r9.j);
                    }
                    r9.n = new dxb(s, 12.0f, r2);
                    vbbVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    gp2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            gp2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // h0c
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = p0c.u0(p0c.b5, this.w.h1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                ubb ubbVar = (ubb) arrayList.get(i);
                if (ubbVar != null && (drawable = ubbVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        ubbVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
