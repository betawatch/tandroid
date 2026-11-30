// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class xn9 extends jh9 implements hqb, pob {
    public final kqb n;
    public final mi9 r;
    public vn9 s;
    public final ArrayList w;
    public boolean x;

    public xn9(Context context, kqb kqbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = kqbVar;
        f(gl.M(16.0f), gl.M(1.0f), gl.M(16.0f), gl.M(8.0f));
        mi9 mi9Var = new mi9(context, kqbVar);
        this.r = mi9Var;
        mi9Var.setPadding(gl.M(2.0f), gl.M(1.0f), gl.M(2.0f), gl.M(1.0f));
        mi9Var.setAllowNewlines(false);
        mi9Var.setInputType(147457);
        mi9Var.setGravity(8388659);
        mi9Var.setTextSize(1, Math.max(8, kha.S0 - 2));
        mi9Var.setTypeface(gl.o1("fonts/rmedium.ttf"));
        mi9Var.setTextColorKey(pqb.Fi);
        mi9Var.setAccentHint(true);
        mi9Var.setHint(sc6.M0(2131754005, null));
        mi9Var.setListener(new gh9(this, (byte) 3));
        mi9Var.setDelegate(new ud9(this, (byte) 8));
        addView(mi9Var, que.e(-1, -2, 51));
        updateColors();
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Fi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vn9 vn9Var = this.s;
        qob textSelectionHelper = vn9Var != null ? ((ek9) vn9Var).a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                apb apbVar = (apb) arrayList.get(i);
                canvas.save();
                canvas.translate(apbVar.getX(), apbVar.getY());
                textSelectionHelper.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        mk0 mk0Var;
        vn9 vn9Var = this.s;
        if (vn9Var == null || (mk0Var = this.a) == null) {
            return;
        }
        long j = mk0Var.t;
        TL_iv.RichText f = uo9.f(this.r.getText());
        HashMap hashMap = ((ek9) vn9Var).a.u3;
        if (f == null || (f instanceof TL_iv.textEmpty)) {
            hashMap.remove(Long.valueOf(j));
        } else {
            hashMap.put(Long.valueOf(j), f);
        }
    }

    public mk0 getRow() {
        return this.a;
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        mi9 mi9Var = this.r;
        Layout layout = mi9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new un9(layout, mi9Var.getPaddingLeft() + mi9Var.getLeft(), mi9Var.getPaddingTop() + mi9Var.getTop(), (byte) 0));
    }

    @Override // hqb
    public final void updateColors() {
        mi9 mi9Var = this.r;
        mi9Var.updateColors();
        int i = pqb.Fi;
        kqb kqbVar = this.n;
        mi9Var.setTextColor(pqb.v0(i, kqbVar));
        mi9Var.setHintTextColor(pqb.p1(0.5f, pqb.v0(i, kqbVar)));
    }
}
