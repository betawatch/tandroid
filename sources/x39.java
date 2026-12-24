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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x39 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final /* synthetic */ y39 h;

    public x39(y39 y39Var, Context context, z09 z09Var) {
        this.h = y39Var;
        this.e = context;
        this.g = z09Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // y48
    public final void a(yvc yvcVar, Object obj) {
        v39 v39Var = (v39) obj;
        View view = v39Var.b;
        if (view != null) {
            yvcVar.removeView(view);
        }
        if (v39Var.a) {
            return;
        }
        t39 t39Var = v39Var.c;
        if (t39Var.getImageReceiver().n0 != null) {
            Drawable s = t39Var.getImageReceiver().s();
            if (s instanceof fn) {
                ((fn) s).w(t39Var);
            }
        }
        t39Var.setRoundRadius(0);
        yvcVar.removeView(t39Var);
        t39Var.getImageReceiver().c();
    }

    @Override // y48
    public final int b() {
        return this.c.size();
    }

    @Override // y48
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((v39) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // y48
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // y48
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(yvc yvcVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap m;
        v39 v39Var = (v39) this.c.get(i);
        int k = k(i);
        y39 y39Var = this.h;
        boolean z3 = y39Var.j1;
        SparseArray sparseArray2 = y39Var.e1;
        ArrayList arrayList = y39Var.c1;
        ArrayList arrayList2 = y39Var.b1;
        ArrayList arrayList3 = y39Var.Y0;
        ArrayList arrayList4 = y39Var.Z0;
        ArrayList arrayList5 = y39Var.a1;
        ArrayList arrayList6 = y39Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            v39Var.a = true;
            w39 w39Var = v39Var.b;
            if (w39Var == null) {
                w39Var = new w39(context);
                v39Var.b = w39Var;
            }
            if (w39Var.getParent() == null) {
                yvcVar.addView(v39Var.b);
            }
            return v39Var;
        }
        v39Var.a = false;
        w39 w39Var2 = v39Var.b;
        if (w39Var2 != null && w39Var2.getParent() != null) {
            yvcVar.removeView(v39Var.b);
        }
        if (v39Var.c == null) {
            t39 t39Var = new t39(y39Var, context, i, this.f);
            v39Var.c = t39Var;
            this.d.set(i, t39Var);
        }
        if (v39Var.c.getParent() == null) {
            yvcVar.addView(v39Var.c);
        }
        v39Var.c.getImageReceiver().x0 = true;
        int i3 = y39Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                gu5 gu5Var = (gu5) arrayList6.get(i3);
                v39Var.c.M = gu5Var != null;
                z = arrayList5.get(i3) == null;
                gu5 gu5Var2 = (gu5) arrayList4.get(i3);
                String str2 = (gu5Var2 == null || !(gu5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + y39Var.F0;
                t39 t39Var2 = v39Var.c;
                vqc vqcVar = (vqc) arrayList5.get(i3);
                gu5 gu5Var3 = (gu5) arrayList3.get(i3);
                gu5 gu5Var4 = (gu5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = t39Var2.a;
                if (vqcVar != null) {
                    imageReceiver.e0(vqcVar);
                } else {
                    imageReceiver.W(gu5Var, null, gu5Var3, null, gu5Var4, str2, null, intValue, null, str3, 1);
                }
                t39Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                v39Var.c.getImageReceiver().h1 = new en4((Object) this, (byte) 25);
                v39Var.c.getImageReceiver().k1 = (byte) 2;
                t39 t39Var3 = v39Var.c;
                int i4 = y39Var.n1;
                int i5 = y39Var.o1;
                t39Var3.t(i4, i4, i5, i5);
                v39Var.c.setTag(Integer.valueOf(i2));
                return v39Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            v39Var.c.getImageReceiver().h1 = new en4((Object) this, (byte) 25);
            v39Var.c.getImageReceiver().k1 = (byte) 2;
            t39 t39Var32 = v39Var.c;
            int i42 = y39Var.n1;
            int i52 = y39Var.o1;
            t39Var32.t(i42, i42, i52, i52);
            v39Var.c.setTag(Integer.valueOf(i2));
            return v39Var;
        }
        mf0 mf0Var = this.g;
        Drawable s = mf0Var == null ? null : mf0Var.getImageReceiver().s();
        if (s instanceof fn) {
            fn fnVar = (fn) s;
            if (fnVar.s()) {
                v39Var.c.setImageDrawable(s);
                fnVar.f(v39Var.c);
                fnVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    v39Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    t39 t39Var4 = v39Var.c;
                    if (t39Var4.I == null) {
                        t39Var4.I = new RadialProgress2(t39Var4, null);
                        RadialProgress2 radialProgress2 = v39Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        v39Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, v39Var.c.I);
                    }
                    if (y39Var.h1) {
                        y39Var.invalidate();
                    } else {
                        y39Var.postInvalidateOnAnimation();
                    }
                }
                v39Var.c.getImageReceiver().h1 = new en4((Object) this, (byte) 25);
                v39Var.c.getImageReceiver().k1 = (byte) 2;
                t39 t39Var322 = v39Var.c;
                int i422 = y39Var.n1;
                int i522 = y39Var.o1;
                t39Var322.t(i422, i422, i522, i522);
                v39Var.c.setTag(Integer.valueOf(i2));
                return v39Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            gu5 gu5Var5 = (gu5) arrayList6.get(i3);
            v39Var.c.M = gu5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!y39Var.K0 || gu5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (gu5Var5.p == 2) {
                    str = "avatar";
                    gu5 gu5Var6 = (gu5) arrayList4.get(i3);
                    mf0 mf0Var2 = this.g;
                    i2 = k;
                    m = (mf0Var2 == null && y39Var.f1) ? mf0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(y39Var.F0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        t39 t39Var5 = v39Var.c;
                        gu5 gu5Var7 = (gu5) arrayList6.get(i3);
                        gu5 gu5Var8 = (gu5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        t39Var5.getClass();
                        t39Var5.a.W(gu5Var7, str, gu5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        t39Var5.f();
                    } else if (y39Var.L0 == null) {
                        t39 t39Var6 = v39Var.c;
                        vqc vqcVar2 = (vqc) arrayList5.get(i3);
                        gu5 gu5Var9 = (gu5) arrayList6.get(i3);
                        gu5 gu5Var10 = (gu5) arrayList3.get(i3);
                        gu5 gu5Var11 = y39Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = t39Var6.a;
                        if (vqcVar2 != null) {
                            imageReceiver2.e0(vqcVar2);
                        } else {
                            imageReceiver2.W(gu5Var9, str, gu5Var10, null, gu5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        t39Var6.f();
                    } else {
                        String str4 = (gu5Var6 == null || !(gu5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        t39 t39Var7 = v39Var.c;
                        vqc vqcVar3 = (vqc) arrayList5.get(i3);
                        gu5 gu5Var12 = (gu5) arrayList3.get(i3);
                        gu5 gu5Var13 = (gu5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = t39Var7.a;
                        if (vqcVar3 != null) {
                            imageReceiver3.e0(vqcVar3);
                        } else {
                            imageReceiver3.W(gu5Var5, null, gu5Var12, null, gu5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        t39Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    v39Var.c.getImageReceiver().h1 = new en4((Object) this, (byte) 25);
                    v39Var.c.getImageReceiver().k1 = (byte) 2;
                    t39 t39Var3222 = v39Var.c;
                    int i4222 = y39Var.n1;
                    int i5222 = y39Var.o1;
                    t39Var3222.t(i4222, i4222, i5222, i5222);
                    v39Var.c.setTag(Integer.valueOf(i2));
                    return v39Var;
                }
            }
            str = null;
            gu5 gu5Var62 = (gu5) arrayList4.get(i3);
            mf0 mf0Var22 = this.g;
            i2 = k;
            if (mf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(y39Var.F0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (y39Var.L0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            v39Var.c.getImageReceiver().h1 = new en4((Object) this, (byte) 25);
            v39Var.c.getImageReceiver().k1 = (byte) 2;
            t39 t39Var32222 = v39Var.c;
            int i42222 = y39Var.n1;
            int i52222 = y39Var.o1;
            t39Var32222.t(i42222, i42222, i52222, i52222);
            v39Var.c.setTag(Integer.valueOf(i2));
            return v39Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        v39Var.c.getImageReceiver().h1 = new en4((Object) this, (byte) 25);
        v39Var.c.getImageReceiver().k1 = (byte) 2;
        t39 t39Var322222 = v39Var.c;
        int i422222 = y39Var.n1;
        int i522222 = y39Var.o1;
        t39Var322222.t(i422222, i422222, i522222, i522222);
        v39Var.c.setTag(Integer.valueOf(i2));
        return v39Var;
    }

    @Override // y48
    public final boolean f(View view, Object obj) {
        v39 v39Var = (v39) obj;
        return v39Var.a ? view == v39Var.b : view == v39Var.c;
    }

    @Override // y48
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((mf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        y39 y39Var = this.h;
        int size = y39Var.Y0.size();
        if (y39Var.j1) {
            size++;
        }
        yj7 yj7Var = y39Var.T0;
        int max = Math.max(yj7Var == null ? 0 : yj7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new v39());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // qk2
    public final int j() {
        y39 y39Var = this.h;
        int size = y39Var.Y0.size();
        if (y39Var.j1) {
            size++;
        }
        if (size >= 2) {
            return y39Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
