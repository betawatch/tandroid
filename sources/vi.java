// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vi extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ s48 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(Activity activity, ui uiVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = uiVar;
        this.c = new y2c(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        y2c y2cVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = j6c.A6;
                ((y2c) obj).c((getWidth() - ((y2c) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, j6c.v0(null, i, false), canvas);
                if (!on6.c0) {
                    boolean z = ((ui) this.e).getValue() % 24 < 12;
                    if (this.b != z || (y2cVar = (y2c) this.d) == null) {
                        this.b = z;
                        y2cVar = new y2c(z ? "AM" : "PM", 18.0f, null);
                        this.d = y2cVar;
                    }
                    y2cVar.c((getWidth() / 2.0f) + cm.M(43.0f), (getHeight() / 2.0f) + cm.M(1.0f), 1.0f, j6c.v0(null, i, false), canvas);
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
        s48 s48Var = this.e;
        switch (b) {
            case 1:
                zi ziVar = (zi) s48Var;
                yi yiVar = (yi) this.d;
                s48 s48Var2 = (s48) obj;
                this.b = true;
                Point point = cm.q;
                i3 = point.x > point.y ? 3 : 5;
                s48Var2.setItemCount(i3);
                yiVar.setItemCount(i3);
                ziVar.setItemCount(i3);
                s48Var2.getLayoutParams().height = cm.M(42.0f) * i3;
                yiVar.getLayoutParams().height = cm.M(42.0f) * i3;
                ziVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                cj cjVar = (cj) s48Var;
                aj ajVar = (aj) this.d;
                s48 s48Var3 = (s48) obj;
                this.b = true;
                Point point2 = cm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                s48Var3.setItemCount(i3);
                ajVar.setItemCount(i3);
                cjVar.setItemCount(i3);
                s48Var3.getLayoutParams().height = cm.M(42.0f) * i3;
                ajVar.getLayoutParams().height = cm.M(42.0f) * i3;
                cjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                hj hjVar = (hj) s48Var;
                gj gjVar = (gj) this.d;
                s48 s48Var4 = (s48) obj;
                this.b = true;
                Point point3 = cm.q;
                i3 = point3.x > point3.y ? 3 : 5;
                s48Var4.setItemCount(i3);
                gjVar.setItemCount(i3);
                hjVar.setItemCount(i3);
                s48Var4.getLayoutParams().height = cm.M(42.0f) * i3;
                gjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                hjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                kj kjVar = (kj) s48Var;
                jj jjVar = (jj) this.d;
                s48 s48Var5 = (s48) obj;
                this.b = true;
                Point point4 = cm.q;
                i3 = point4.x > point4.y ? 3 : 5;
                s48Var5.setItemCount(i3);
                jjVar.setItemCount(i3);
                kjVar.setItemCount(i3);
                s48Var5.getLayoutParams().height = cm.M(42.0f) * i3;
                jjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                kjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                pj pjVar = (pj) this.d;
                oj ojVar = (oj) obj;
                this.b = true;
                Point point5 = cm.q;
                i3 = point5.x > point5.y ? 3 : 5;
                ojVar.setItemCount(i3);
                ojVar.getLayoutParams().height = cm.M(42.0f) * i3;
                pjVar.setItemCount(i3);
                pjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var.setItemCount(i3);
                s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                s48 s48Var6 = (s48) this.d;
                s48 s48Var7 = (s48) obj;
                this.b = true;
                Point point6 = cm.q;
                i3 = point6.x > point6.y ? 3 : 5;
                s48Var7.setItemCount(i3);
                s48Var6.setItemCount(i3);
                s48Var.setItemCount(i3);
                s48Var7.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var6.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                xj xjVar = (xj) s48Var;
                wj wjVar = (wj) this.d;
                s48 s48Var8 = (s48) obj;
                this.b = true;
                Point point7 = cm.q;
                i3 = point7.x > point7.y ? 3 : 5;
                s48Var8.setItemCount(i3);
                wjVar.setItemCount(i3);
                xjVar.setItemCount(i3);
                s48Var8.getLayoutParams().height = cm.M(42.0f) * i3;
                wjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                xjVar.getLayoutParams().height = cm.M(42.0f) * i3;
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
    public /* synthetic */ vi(Context context, s48 s48Var, s48 s48Var2, s48 s48Var3, byte b) {
        super(context);
        this.a = b;
        this.c = s48Var;
        this.d = s48Var2;
        this.e = s48Var3;
        this.b = false;
    }
}
