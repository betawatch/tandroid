// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vu8 extends th2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public vf0 g;
    public final /* synthetic */ wu8 h;

    public vu8(wu8 wu8Var, Context context, js8 js8Var) {
        this.h = wu8Var;
        this.e = context;
        this.g = js8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // iy7
    public final void a(drf drfVar, Object obj) {
        tu8 tu8Var = (tu8) obj;
        View view = tu8Var.b;
        if (view != null) {
            drfVar.removeView(view);
        }
        if (tu8Var.a) {
            return;
        }
        ru8 ru8Var = tu8Var.c;
        if (ru8Var.getImageReceiver().q0 != null) {
            Drawable s = ru8Var.getImageReceiver().s();
            if (s instanceof tn) {
                ((tn) s).w(ru8Var);
            }
        }
        ru8Var.setRoundRadius(0);
        drfVar.removeView(ru8Var);
        ru8Var.getImageReceiver().c();
    }

    @Override // iy7
    public final int b() {
        return this.c.size();
    }

    @Override // iy7
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((tu8) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // iy7
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // iy7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(drf drfVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap m;
        tu8 tu8Var = (tu8) this.c.get(i);
        int k = k(i);
        wu8 wu8Var = this.h;
        boolean z3 = wu8Var.m1;
        SparseArray sparseArray2 = wu8Var.h1;
        ArrayList arrayList = wu8Var.f1;
        ArrayList arrayList2 = wu8Var.e1;
        ArrayList arrayList3 = wu8Var.b1;
        ArrayList arrayList4 = wu8Var.c1;
        ArrayList arrayList5 = wu8Var.d1;
        ArrayList arrayList6 = wu8Var.a1;
        Context context = this.e;
        if (z3 && k == 0) {
            tu8Var.a = true;
            uu8 uu8Var = tu8Var.b;
            if (uu8Var == null) {
                uu8Var = new uu8(context);
                tu8Var.b = uu8Var;
            }
            if (uu8Var.getParent() == null) {
                drfVar.addView(tu8Var.b);
            }
            return tu8Var;
        }
        tu8Var.a = false;
        uu8 uu8Var2 = tu8Var.b;
        if (uu8Var2 != null && uu8Var2.getParent() != null) {
            drfVar.removeView(tu8Var.b);
        }
        if (tu8Var.c == null) {
            ru8 ru8Var = new ru8(wu8Var, context, i, this.f);
            tu8Var.c = ru8Var;
            this.d.set(i, ru8Var);
        }
        if (tu8Var.c.getParent() == null) {
            drfVar.addView(tu8Var.c);
        }
        tu8Var.c.getImageReceiver().A0 = true;
        int i3 = wu8Var.m1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                vo5 vo5Var = (vo5) arrayList6.get(i3);
                tu8Var.c.P = vo5Var != null;
                z = arrayList5.get(i3) == null;
                vo5 vo5Var2 = (vo5) arrayList4.get(i3);
                String str2 = (vo5Var2 == null || !(vo5Var2.k instanceof znc)) ? null : "b";
                String str3 = "avatar_" + wu8Var.I0;
                ru8 ru8Var2 = tu8Var.c;
                pkf pkfVar = (pkf) arrayList5.get(i3);
                vo5 vo5Var3 = (vo5) arrayList3.get(i3);
                vo5 vo5Var4 = (vo5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = ru8Var2.a;
                if (pkfVar != null) {
                    imageReceiver.e0(pkfVar);
                } else {
                    imageReceiver.W(vo5Var, null, vo5Var3, null, vo5Var4, str2, null, intValue, null, str3, 1);
                }
                ru8Var2.g();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                tu8Var.c.getImageReceiver().k1 = new dk8(this, (byte) 3);
                tu8Var.c.getImageReceiver().n1 = (byte) 2;
                ru8 ru8Var3 = tu8Var.c;
                int i4 = wu8Var.q1;
                int i5 = wu8Var.r1;
                ru8Var3.t(i4, i4, i5, i5);
                tu8Var.c.setTag(Integer.valueOf(i2));
                return tu8Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            tu8Var.c.getImageReceiver().k1 = new dk8(this, (byte) 3);
            tu8Var.c.getImageReceiver().n1 = (byte) 2;
            ru8 ru8Var32 = tu8Var.c;
            int i42 = wu8Var.q1;
            int i52 = wu8Var.r1;
            ru8Var32.t(i42, i42, i52, i52);
            tu8Var.c.setTag(Integer.valueOf(i2));
            return tu8Var;
        }
        vf0 vf0Var = this.g;
        Drawable s = vf0Var == null ? null : vf0Var.getImageReceiver().s();
        if (s instanceof tn) {
            tn tnVar = (tn) s;
            if (tnVar.s()) {
                tu8Var.c.setImageDrawable(s);
                tnVar.f(tu8Var.c);
                tnVar.V = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    tu8Var.c.L = (RadialProgress2) sparseArray3.get(i3);
                    ru8 ru8Var4 = tu8Var.c;
                    if (ru8Var4.L == null) {
                        ru8Var4.L = new RadialProgress2(ru8Var4, null);
                        RadialProgress2 radialProgress2 = tu8Var.c.L;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        tu8Var.c.L.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, tu8Var.c.L);
                    }
                    if (wu8Var.k1) {
                        wu8Var.invalidate();
                    } else {
                        wu8Var.postInvalidateOnAnimation();
                    }
                }
                tu8Var.c.getImageReceiver().k1 = new dk8(this, (byte) 3);
                tu8Var.c.getImageReceiver().n1 = (byte) 2;
                ru8 ru8Var322 = tu8Var.c;
                int i422 = wu8Var.q1;
                int i522 = wu8Var.r1;
                ru8Var322.t(i422, i422, i522, i522);
                tu8Var.c.setTag(Integer.valueOf(i2));
                return tu8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            vo5 vo5Var5 = (vo5) arrayList6.get(i3);
            tu8Var.c.P = vo5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!wu8Var.N0 || vo5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (vo5Var5.p == 2) {
                    str = "avatar";
                    vo5 vo5Var6 = (vo5) arrayList4.get(i3);
                    vf0 vf0Var2 = this.g;
                    i2 = k;
                    m = (vf0Var2 == null && wu8Var.i1) ? vf0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(wu8Var.I0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        ru8 ru8Var5 = tu8Var.c;
                        vo5 vo5Var7 = (vo5) arrayList6.get(i3);
                        vo5 vo5Var8 = (vo5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        ru8Var5.getClass();
                        ru8Var5.a.W(vo5Var7, str, vo5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        ru8Var5.g();
                    } else if (wu8Var.O0 == null) {
                        ru8 ru8Var6 = tu8Var.c;
                        pkf pkfVar2 = (pkf) arrayList5.get(i3);
                        vo5 vo5Var9 = (vo5) arrayList6.get(i3);
                        vo5 vo5Var10 = (vo5) arrayList3.get(i3);
                        vo5 vo5Var11 = wu8Var.O0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = ru8Var6.a;
                        if (pkfVar2 != null) {
                            imageReceiver2.e0(pkfVar2);
                        } else {
                            imageReceiver2.W(vo5Var9, str, vo5Var10, null, vo5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        ru8Var6.g();
                    } else {
                        String str4 = (vo5Var6 == null || !(vo5Var6.k instanceof znc)) ? null : "b";
                        ru8 ru8Var7 = tu8Var.c;
                        pkf pkfVar3 = (pkf) arrayList5.get(i3);
                        vo5 vo5Var12 = (vo5) arrayList3.get(i3);
                        vo5 vo5Var13 = (vo5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = ru8Var7.a;
                        if (pkfVar3 != null) {
                            imageReceiver3.e0(pkfVar3);
                        } else {
                            imageReceiver3.W(vo5Var5, null, vo5Var12, null, vo5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        ru8Var7.g();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    tu8Var.c.getImageReceiver().k1 = new dk8(this, (byte) 3);
                    tu8Var.c.getImageReceiver().n1 = (byte) 2;
                    ru8 ru8Var3222 = tu8Var.c;
                    int i4222 = wu8Var.q1;
                    int i5222 = wu8Var.r1;
                    ru8Var3222.t(i4222, i4222, i5222, i5222);
                    tu8Var.c.setTag(Integer.valueOf(i2));
                    return tu8Var;
                }
            }
            str = null;
            vo5 vo5Var62 = (vo5) arrayList4.get(i3);
            vf0 vf0Var22 = this.g;
            i2 = k;
            if (vf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(wu8Var.I0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (wu8Var.O0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            tu8Var.c.getImageReceiver().k1 = new dk8(this, (byte) 3);
            tu8Var.c.getImageReceiver().n1 = (byte) 2;
            ru8 ru8Var32222 = tu8Var.c;
            int i42222 = wu8Var.q1;
            int i52222 = wu8Var.r1;
            ru8Var32222.t(i42222, i42222, i52222, i52222);
            tu8Var.c.setTag(Integer.valueOf(i2));
            return tu8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        tu8Var.c.getImageReceiver().k1 = new dk8(this, (byte) 3);
        tu8Var.c.getImageReceiver().n1 = (byte) 2;
        ru8 ru8Var322222 = tu8Var.c;
        int i422222 = wu8Var.q1;
        int i522222 = wu8Var.r1;
        ru8Var322222.t(i422222, i422222, i522222, i522222);
        tu8Var.c.setTag(Integer.valueOf(i2));
        return tu8Var;
    }

    @Override // iy7
    public final boolean f(View view, Object obj) {
        tu8 tu8Var = (tu8) obj;
        return tu8Var.a ? view == tu8Var.b : view == tu8Var.c;
    }

    @Override // iy7
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((vf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        wu8 wu8Var = this.h;
        int size = wu8Var.b1.size();
        if (wu8Var.m1) {
            size++;
        }
        ad7 ad7Var = wu8Var.W0;
        int max = Math.max(ad7Var == null ? 0 : ad7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new tu8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // th2
    public final int j() {
        wu8 wu8Var = this.h;
        int size = wu8Var.b1.size();
        if (wu8Var.m1) {
            size++;
        }
        if (size >= 2) {
            return wu8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
