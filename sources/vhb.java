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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vhb extends View implements c6c {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final hn h;
    public float n;
    public uhb r;
    public yvc s;
    public final /* synthetic */ whb w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vhb(whb whbVar, Context context, boolean z) {
        super(context);
        this.w = whbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new hn(this, 0L, 320L, i83.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cm.M(3.0f));
        paint.setColor(j6c.u0(j6c.b5, whbVar.k1));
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
            ((uhb) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((uhb) arrayList.get(i2)).a(canvas);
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
            ((uhb) arrayList.get(i)).k.H();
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
            ((uhb) arrayList.get(i)).k.J();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uhb uhbVar;
        yvc yvcVar;
        if (motionEvent.getAction() == 0) {
            uhb uhbVar2 = this.r;
            if (uhbVar2 != null) {
                uhbVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((uhb) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (uhb) arrayList.get(i);
                    break;
                }
                i++;
            }
            uhb uhbVar3 = this.r;
            if (uhbVar3 != null) {
                uhbVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (uhbVar = this.r) != null && !uhbVar.p && uhbVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (yvcVar = this.s) != null) {
                yvcVar.a(Long.valueOf(this.r.j));
            }
            uhb uhbVar4 = this.r;
            if (uhbVar4 != null) {
                uhbVar4.q.c(false);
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
            uhb uhbVar = (uhb) arrayList.get(i);
            if (uhbVar.i) {
                uhbVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(yvc yvcVar) {
        this.s = yvcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [hn] */
    /* JADX WARN: Type inference failed for: r11v4, types: [hn] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [uhb] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, uhb] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, uhb] */
    /* JADX WARN: Type inference failed for: r9v9, types: [uhb] */
    public void setSenders(ArrayList<rhb> arrayList) {
        ArrayList arrayList2;
        mq2[] mq2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<rhb> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            mq2VarArr = null;
            rhb rhbVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            uhb uhbVar = (uhb) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                rhb rhbVar2 = arrayList3.get(i2);
                boolean z = rhbVar2.b;
                if ((z && uhbVar.i) || (!uhbVar.i && !z && rhbVar2.c == uhbVar.j)) {
                    rhbVar = arrayList3.get(i2);
                    break;
                }
            }
            if (rhbVar == null) {
                uhbVar.k.J();
                arrayList2.remove(i);
                i--;
                uhbVar.a = -1;
                r7.add(uhbVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            rhb rhbVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                uhb uhbVar2 = (uhb) arrayList2.get(i4);
                if (!uhbVar2.i) {
                    if (!rhbVar3.b && uhbVar2.j == rhbVar3.c) {
                        r9 = (uhb) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (rhbVar3.b) {
                        r9 = (uhb) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = mq2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    uhb uhbVar3 = (uhb) r7.get(i5);
                    if (!uhbVar3.i) {
                        if (!rhbVar3.b && uhbVar3.j == rhbVar3.c) {
                            r9 = (uhb) r7.get(i5);
                            break;
                        }
                    } else {
                        if (rhbVar3.b) {
                            r9 = (uhb) r7.get(i5);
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
                r9 = new uhb(this, rhbVar3.b, rhbVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            vhb vhbVar = r9.w;
            whb whbVar = vhbVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = rhbVar3.d;
            Paint paint = r9.h;
            r9.o = new y2c(fhb.c1("⭐️".concat(on6.E(j, ',')), 0.85f, mq2VarArr), 12.0f, cm.q1("fonts/num.otf"));
            boolean z2 = vhbVar.c;
            int i6 = whbVar.l1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(16.0f), new int[]{ir5.b(i6, i7, 4), ir5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = lq2.f(0.5f, ir5.b(i6, i7, 4), ir5.b(i6, i7, 3));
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
                r9.u = new y2c(String.valueOf(i8), 10.0f, cm.q1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = vhbVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = vhbVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.b5, whbVar.k1), mode));
                }
            }
            if (rhbVar3.b) {
                r9.b(this.w.x1);
            } else {
                boolean z3 = rhbVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = on6.M0(2131744572, null);
                    } else {
                        r2 = null;
                        s = gl3.s(r9.j);
                    }
                    r9.n = new y2c(s, 12.0f, r2);
                    vhbVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    mq2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            mq2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // c6c
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = j6c.u0(j6c.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                uhb uhbVar = (uhb) arrayList.get(i);
                if (uhbVar != null && (drawable = uhbVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        uhbVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
