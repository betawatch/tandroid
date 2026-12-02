// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zh extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ pu7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(Activity activity, yh yhVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = yhVar;
        this.c = new upb(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        upb upbVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = etb.G6;
                ((upb) obj).c((getWidth() - ((upb) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, etb.w0(null, i, false), canvas);
                if (!ue6.c0) {
                    boolean z = ((yh) this.e).getValue() % 24 < 12;
                    if (this.b != z || (upbVar = (upb) this.d) == null) {
                        this.b = z;
                        upbVar = new upb(z ? "AM" : "PM", 18.0f, null);
                        this.d = upbVar;
                    }
                    upbVar.c((getWidth() / 2.0f) + gl.M(43.0f), (getHeight() / 2.0f) + gl.M(1.0f), 1.0f, etb.w0(null, i, false), canvas);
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
        pu7 pu7Var = this.e;
        switch (b) {
            case 1:
                di diVar = (di) pu7Var;
                ci ciVar = (ci) this.d;
                pu7 pu7Var2 = (pu7) obj;
                this.b = true;
                Point point = gl.q;
                i3 = point.x > point.y ? 3 : 5;
                pu7Var2.setItemCount(i3);
                ciVar.setItemCount(i3);
                diVar.setItemCount(i3);
                pu7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
                ciVar.getLayoutParams().height = gl.M(42.0f) * i3;
                diVar.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                gi giVar = (gi) pu7Var;
                ei eiVar = (ei) this.d;
                pu7 pu7Var3 = (pu7) obj;
                this.b = true;
                Point point2 = gl.q;
                i3 = point2.x > point2.y ? 3 : 5;
                pu7Var3.setItemCount(i3);
                eiVar.setItemCount(i3);
                giVar.setItemCount(i3);
                pu7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
                eiVar.getLayoutParams().height = gl.M(42.0f) * i3;
                giVar.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                li liVar = (li) pu7Var;
                ki kiVar = (ki) this.d;
                pu7 pu7Var4 = (pu7) obj;
                this.b = true;
                Point point3 = gl.q;
                i3 = point3.x > point3.y ? 3 : 5;
                pu7Var4.setItemCount(i3);
                kiVar.setItemCount(i3);
                liVar.setItemCount(i3);
                pu7Var4.getLayoutParams().height = gl.M(42.0f) * i3;
                kiVar.getLayoutParams().height = gl.M(42.0f) * i3;
                liVar.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                oi oiVar = (oi) pu7Var;
                ni niVar = (ni) this.d;
                pu7 pu7Var5 = (pu7) obj;
                this.b = true;
                Point point4 = gl.q;
                i3 = point4.x > point4.y ? 3 : 5;
                pu7Var5.setItemCount(i3);
                niVar.setItemCount(i3);
                oiVar.setItemCount(i3);
                pu7Var5.getLayoutParams().height = gl.M(42.0f) * i3;
                niVar.getLayoutParams().height = gl.M(42.0f) * i3;
                oiVar.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                ti tiVar = (ti) this.d;
                si siVar = (si) obj;
                this.b = true;
                Point point5 = gl.q;
                i3 = point5.x > point5.y ? 3 : 5;
                siVar.setItemCount(i3);
                siVar.getLayoutParams().height = gl.M(42.0f) * i3;
                tiVar.setItemCount(i3);
                tiVar.getLayoutParams().height = gl.M(42.0f) * i3;
                pu7Var.setItemCount(i3);
                pu7Var.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                pu7 pu7Var6 = (pu7) this.d;
                pu7 pu7Var7 = (pu7) obj;
                this.b = true;
                Point point6 = gl.q;
                i3 = point6.x > point6.y ? 3 : 5;
                pu7Var7.setItemCount(i3);
                pu7Var6.setItemCount(i3);
                pu7Var.setItemCount(i3);
                pu7Var7.getLayoutParams().height = gl.M(42.0f) * i3;
                pu7Var6.getLayoutParams().height = gl.M(42.0f) * i3;
                pu7Var.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                bj bjVar = (bj) pu7Var;
                aj ajVar = (aj) this.d;
                pu7 pu7Var8 = (pu7) obj;
                this.b = true;
                Point point7 = gl.q;
                i3 = point7.x > point7.y ? 3 : 5;
                pu7Var8.setItemCount(i3);
                ajVar.setItemCount(i3);
                bjVar.setItemCount(i3);
                pu7Var8.getLayoutParams().height = gl.M(42.0f) * i3;
                ajVar.getLayoutParams().height = gl.M(42.0f) * i3;
                bjVar.getLayoutParams().height = gl.M(42.0f) * i3;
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
    public /* synthetic */ zh(Context context, pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = pu7Var;
        this.d = pu7Var2;
        this.e = pu7Var3;
        this.b = false;
    }
}
