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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w9b extends View implements oxb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final gn h;
    public float n;
    public v9b r;
    public qmc s;
    public final /* synthetic */ x9b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9b(x9b x9bVar, Context context, boolean z) {
        super(context);
        this.w = x9bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gn(this, 0L, 320L, f73.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(3.0f));
        paint.setColor(vxb.u0(vxb.b5, x9bVar.h1));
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
            ((v9b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((v9b) arrayList.get(i2)).a(canvas);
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
            ((v9b) arrayList.get(i)).k.I();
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
            ((v9b) arrayList.get(i)).k.K();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v9b v9bVar;
        qmc qmcVar;
        if (motionEvent.getAction() == 0) {
            v9b v9bVar2 = this.r;
            if (v9bVar2 != null) {
                v9bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((v9b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (v9b) arrayList.get(i);
                    break;
                }
                i++;
            }
            v9b v9bVar3 = this.r;
            if (v9bVar3 != null) {
                v9bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (v9bVar = this.r) != null && !v9bVar.p && v9bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (qmcVar = this.s) != null) {
                qmcVar.a(Long.valueOf(this.r.j));
            }
            v9b v9bVar4 = this.r;
            if (v9bVar4 != null) {
                v9bVar4.q.c(false);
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
            v9b v9bVar = (v9b) arrayList.get(i);
            if (v9bVar.i) {
                v9bVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(qmc qmcVar) {
        this.s = qmcVar;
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
    /* JADX WARN: Type inference failed for: r9v5, types: [v9b] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, v9b] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, v9b] */
    /* JADX WARN: Type inference failed for: r9v9, types: [v9b] */
    public void setSenders(ArrayList<s9b> arrayList) {
        ArrayList arrayList2;
        ip2[] ip2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<s9b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            ip2VarArr = null;
            s9b s9bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            v9b v9bVar = (v9b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                s9b s9bVar2 = arrayList3.get(i2);
                boolean z = s9bVar2.b;
                if ((z && v9bVar.i) || (!v9bVar.i && !z && s9bVar2.c == v9bVar.j)) {
                    s9bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (s9bVar == null) {
                v9bVar.k.K();
                arrayList2.remove(i);
                i--;
                v9bVar.a = -1;
                r7.add(v9bVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            s9b s9bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                v9b v9bVar2 = (v9b) arrayList2.get(i4);
                if (!v9bVar2.i) {
                    if (!s9bVar3.b && v9bVar2.j == s9bVar3.c) {
                        r9 = (v9b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (s9bVar3.b) {
                        r9 = (v9b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = ip2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    v9b v9bVar3 = (v9b) r7.get(i5);
                    if (!v9bVar3.i) {
                        if (!s9bVar3.b && v9bVar3.j == s9bVar3.c) {
                            r9 = (v9b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (s9bVar3.b) {
                            r9 = (v9b) r7.get(i5);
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
                r9 = new v9b(this, s9bVar3.b, s9bVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            w9b w9bVar = r9.w;
            x9b x9bVar = w9bVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = s9bVar3.d;
            Paint paint = r9.h;
            r9.o = new mub(g9b.V0("⭐️".concat(fi6.E(j, ',')), 0.85f, ip2VarArr), 12.0f, bm.q1("fonts/num.otf"));
            boolean z2 = w9bVar.c;
            int i6 = x9bVar.i1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), new int[]{lm5.b(i6, i7, 4), lm5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = hp2.f(0.5f, lm5.b(i6, i7, 4), lm5.b(i6, i7, 3));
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
                r9.u = new mub(String.valueOf(i8), 10.0f, bm.q1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = w9bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = w9bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(vxb.u0(vxb.b5, x9bVar.h1), mode));
                }
            }
            if (s9bVar3.b) {
                r9.b(this.w.u1);
            } else {
                boolean z3 = s9bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = fi6.M0(2131744608, null);
                    } else {
                        r2 = null;
                        s = ri3.s(r9.j);
                    }
                    r9.n = new mub(s, 12.0f, r2);
                    w9bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    ip2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            ip2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // oxb
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = vxb.u0(vxb.b5, this.w.h1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                v9b v9bVar = (v9b) arrayList.get(i);
                if (v9bVar != null && (drawable = v9bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        v9bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
