// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ h68 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(Activity activity, uj ujVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = ujVar;
        this.c = new z4c(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        z4c z4cVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = l8c.A6;
                ((z4c) obj).c((getWidth() - ((z4c) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, l8c.v0(null, i, false), canvas);
                if (!xo6.c0) {
                    boolean z = ((uj) this.e).getValue() % 24 < 12;
                    if (this.b != z || (z4cVar = (z4c) this.d) == null) {
                        this.b = z;
                        z4cVar = new z4c(z ? "AM" : "PM", 18.0f, null);
                        this.d = z4cVar;
                    }
                    z4cVar.c((getWidth() / 2.0f) + cn.M(43.0f), (getHeight() / 2.0f) + cn.M(1.0f), 1.0f, l8c.v0(null, i, false), canvas);
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        Object obj = this.c;
        h68 h68Var = this.e;
        switch (b) {
            case 1:
                zj zjVar = (zj) h68Var;
                yj yjVar = (yj) this.d;
                h68 h68Var2 = (h68) obj;
                this.b = true;
                Point point = cn.q;
                i3 = point.x > point.y ? 3 : 5;
                h68Var2.setItemCount(i3);
                yjVar.setItemCount(i3);
                zjVar.setItemCount(i3);
                h68Var2.getLayoutParams().height = cn.M(42.0f) * i3;
                yjVar.getLayoutParams().height = cn.M(42.0f) * i3;
                zjVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                ck ckVar = (ck) h68Var;
                ak akVar = (ak) this.d;
                h68 h68Var3 = (h68) obj;
                this.b = true;
                Point point2 = cn.q;
                i3 = point2.x > point2.y ? 3 : 5;
                h68Var3.setItemCount(i3);
                akVar.setItemCount(i3);
                ckVar.setItemCount(i3);
                h68Var3.getLayoutParams().height = cn.M(42.0f) * i3;
                akVar.getLayoutParams().height = cn.M(42.0f) * i3;
                ckVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                hk hkVar = (hk) h68Var;
                gk gkVar = (gk) this.d;
                h68 h68Var4 = (h68) obj;
                this.b = true;
                Point point3 = cn.q;
                i3 = point3.x > point3.y ? 3 : 5;
                h68Var4.setItemCount(i3);
                gkVar.setItemCount(i3);
                hkVar.setItemCount(i3);
                h68Var4.getLayoutParams().height = cn.M(42.0f) * i3;
                gkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                hkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                kk kkVar = (kk) h68Var;
                jk jkVar = (jk) this.d;
                h68 h68Var5 = (h68) obj;
                this.b = true;
                Point point4 = cn.q;
                i3 = point4.x > point4.y ? 3 : 5;
                h68Var5.setItemCount(i3);
                jkVar.setItemCount(i3);
                kkVar.setItemCount(i3);
                h68Var5.getLayoutParams().height = cn.M(42.0f) * i3;
                jkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                kkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                pk pkVar = (pk) this.d;
                ok okVar = (ok) obj;
                this.b = true;
                Point point5 = cn.q;
                i3 = point5.x > point5.y ? 3 : 5;
                okVar.setItemCount(i3);
                okVar.getLayoutParams().height = cn.M(42.0f) * i3;
                pkVar.setItemCount(i3);
                pkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                h68Var.setItemCount(i3);
                h68Var.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                h68 h68Var6 = (h68) this.d;
                h68 h68Var7 = (h68) obj;
                this.b = true;
                Point point6 = cn.q;
                i3 = point6.x > point6.y ? 3 : 5;
                h68Var7.setItemCount(i3);
                h68Var6.setItemCount(i3);
                h68Var.setItemCount(i3);
                h68Var7.getLayoutParams().height = cn.M(42.0f) * i3;
                h68Var6.getLayoutParams().height = cn.M(42.0f) * i3;
                h68Var.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                xk xkVar = (xk) h68Var;
                wk wkVar = (wk) this.d;
                h68 h68Var8 = (h68) obj;
                this.b = true;
                Point point7 = cn.q;
                i3 = point7.x > point7.y ? 3 : 5;
                h68Var8.setItemCount(i3);
                wkVar.setItemCount(i3);
                xkVar.setItemCount(i3);
                h68Var8.getLayoutParams().height = cn.M(42.0f) * i3;
                wkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                xkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 2:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 3:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 4:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 5:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 6:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 7:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj(Context context, h68 h68Var, h68 h68Var2, h68 h68Var3, byte b) {
        super(context);
        this.a = b;
        this.c = h68Var;
        this.d = h68Var2;
        this.e = h68Var3;
        this.b = false;
    }
}
