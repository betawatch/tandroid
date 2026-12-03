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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class v5b extends View implements ptb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final tm h;
    public float n;
    public u5b r;
    public qic s;
    public final /* synthetic */ w5b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5b(w5b w5bVar, Context context, boolean z) {
        super(context);
        this.w = w5bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new tm(this, 0L, 320L, j63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(ol.M(3.0f));
        paint.setColor(xtb.v0(xtb.h5, w5bVar.h1));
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
            ((u5b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((u5b) arrayList.get(i2)).a(canvas);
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
            ((u5b) arrayList.get(i)).k.I();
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
            ((u5b) arrayList.get(i)).k.K();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u5b u5bVar;
        qic qicVar;
        if (motionEvent.getAction() == 0) {
            u5b u5bVar2 = this.r;
            if (u5bVar2 != null) {
                u5bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((u5b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (u5b) arrayList.get(i);
                    break;
                }
                i++;
            }
            u5b u5bVar3 = this.r;
            if (u5bVar3 != null) {
                u5bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (u5bVar = this.r) != null && !u5bVar.p && u5bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (qicVar = this.s) != null) {
                qicVar.a(Long.valueOf(this.r.j));
            }
            u5b u5bVar4 = this.r;
            if (u5bVar4 != null) {
                u5bVar4.q.c(false);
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
            u5b u5bVar = (u5b) arrayList.get(i);
            if (u5bVar.i) {
                u5bVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(qic qicVar) {
        this.s = qicVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [tm] */
    /* JADX WARN: Type inference failed for: r11v4, types: [tm] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [u5b] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, u5b] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, u5b] */
    /* JADX WARN: Type inference failed for: r9v9, types: [u5b] */
    public void setSenders(ArrayList<r5b> arrayList) {
        ArrayList arrayList2;
        mo2[] mo2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<r5b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            mo2VarArr = null;
            r5b r5bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            u5b u5bVar = (u5b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                r5b r5bVar2 = arrayList3.get(i2);
                boolean z = r5bVar2.b;
                if ((z && u5bVar.i) || (!u5bVar.i && !z && r5bVar2.c == u5bVar.j)) {
                    r5bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (r5bVar == null) {
                u5bVar.k.K();
                arrayList2.remove(i);
                i--;
                u5bVar.a = -1;
                r7.add(u5bVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            r5b r5bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                u5b u5bVar2 = (u5b) arrayList2.get(i4);
                if (!u5bVar2.i) {
                    if (!r5bVar3.b && u5bVar2.j == r5bVar3.c) {
                        r9 = (u5b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (r5bVar3.b) {
                        r9 = (u5b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = mo2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    u5b u5bVar3 = (u5b) r7.get(i5);
                    if (!u5bVar3.i) {
                        if (!r5bVar3.b && u5bVar3.j == r5bVar3.c) {
                            r9 = (u5b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (r5bVar3.b) {
                            r9 = (u5b) r7.get(i5);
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
                r9 = new u5b(this, r5bVar3.b, r5bVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            v5b v5bVar = r9.w;
            w5b w5bVar = v5bVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = r5bVar3.d;
            Paint paint = r9.h;
            r9.o = new nqb(f5b.U0("⭐️".concat(pf6.E(j, ',')), 0.85f, mo2VarArr), 12.0f, ol.o1("fonts/num.otf"));
            boolean z2 = v5bVar.c;
            int i6 = w5bVar.i1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(16.0f), new int[]{yj5.b(i6, i7, 4), yj5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = lo2.f(0.5f, yj5.b(i6, i7, 4), yj5.b(i6, i7, 3));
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
                r9.u = new nqb(String.valueOf(i8), 10.0f, ol.o1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = v5bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = v5bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.h5, w5bVar.h1), mode));
                }
            }
            if (r5bVar3.b) {
                r9.b(this.w.u1);
            } else {
                boolean z3 = r5bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = pf6.M0(2131744691, null);
                    } else {
                        r2 = null;
                        s = uh3.s(r9.j);
                    }
                    r9.n = new nqb(s, 12.0f, r2);
                    v5bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    mo2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            mo2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // ptb
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = xtb.v0(xtb.h5, this.w.h1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                u5b u5bVar = (u5b) arrayList.get(i);
                if (u5bVar != null && (drawable = u5bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        u5bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
