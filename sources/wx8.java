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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wx8 extends ij2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public ne0 g;
    public final /* synthetic */ xx8 h;

    public wx8(xx8 xx8Var, Context context, bv8 bv8Var) {
        this.h = xx8Var;
        this.e = context;
        this.g = bv8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // dz7
    public final void a(lnc lncVar, Object obj) {
        ux8 ux8Var = (ux8) obj;
        View view = ux8Var.b;
        if (view != null) {
            lncVar.removeView(view);
        }
        if (ux8Var.a) {
            return;
        }
        sx8 sx8Var = ux8Var.c;
        if (sx8Var.getImageReceiver().n0 != null) {
            Drawable t = sx8Var.getImageReceiver().t();
            if (t instanceof km) {
                ((km) t).w(sx8Var);
            }
        }
        sx8Var.setRoundRadius(0);
        lncVar.removeView(sx8Var);
        sx8Var.getImageReceiver().c();
    }

    @Override // dz7
    public final int b() {
        return this.c.size();
    }

    @Override // dz7
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ux8) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // dz7
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac  */
    @Override // dz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(lnc lncVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        ux8 ux8Var = (ux8) this.c.get(i);
        int k = k(i);
        xx8 xx8Var = this.h;
        boolean z3 = xx8Var.j1;
        SparseArray sparseArray2 = xx8Var.e1;
        ArrayList arrayList = xx8Var.c1;
        ArrayList arrayList2 = xx8Var.b1;
        ArrayList arrayList3 = xx8Var.Y0;
        ArrayList arrayList4 = xx8Var.Z0;
        ArrayList arrayList5 = xx8Var.a1;
        ArrayList arrayList6 = xx8Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            ux8Var.a = true;
            vx8 vx8Var = ux8Var.b;
            if (vx8Var == null) {
                vx8Var = new vx8(context);
                ux8Var.b = vx8Var;
            }
            if (vx8Var.getParent() == null) {
                lncVar.addView(ux8Var.b);
            }
            return ux8Var;
        }
        ux8Var.a = false;
        vx8 vx8Var2 = ux8Var.b;
        if (vx8Var2 != null && vx8Var2.getParent() != null) {
            lncVar.removeView(ux8Var.b);
        }
        if (ux8Var.c == null) {
            sx8 sx8Var = new sx8(xx8Var, context, i, this.f);
            ux8Var.c = sx8Var;
            this.d.set(i, sx8Var);
        }
        if (ux8Var.c.getParent() == null) {
            lncVar.addView(ux8Var.c);
        }
        ux8Var.c.getImageReceiver().x0 = true;
        int i3 = xx8Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                iq5 iq5Var = (iq5) arrayList6.get(i3);
                ux8Var.c.M = iq5Var != null;
                z = arrayList5.get(i3) == null;
                iq5 iq5Var2 = (iq5) arrayList4.get(i3);
                String str2 = (iq5Var2 == null || !(iq5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + xx8Var.F0;
                sx8 sx8Var2 = ux8Var.c;
                pic picVar = (pic) arrayList5.get(i3);
                iq5 iq5Var3 = (iq5) arrayList3.get(i3);
                iq5 iq5Var4 = (iq5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = sx8Var2.a;
                if (picVar != null) {
                    imageReceiver.g0(picVar);
                } else {
                    imageReceiver.Y(iq5Var, null, iq5Var3, null, iq5Var4, str2, null, intValue, null, str3, 1);
                }
                sx8Var2.f();
                if (i3 >= 0) {
                }
                if (z) {
                }
                ux8Var.c.getImageReceiver().h1 = new ru8(this, (byte) 1);
                ux8Var.c.getImageReceiver().l1 = (byte) 2;
                sx8 sx8Var3 = ux8Var.c;
                int i4 = xx8Var.n1;
                int i5 = xx8Var.o1;
                sx8Var3.t(i4, i4, i5, i5);
                ux8Var.c.setTag(Integer.valueOf(i2));
                return ux8Var;
            }
            z = false;
            if (i3 >= 0) {
            }
            if (z) {
            }
            ux8Var.c.getImageReceiver().h1 = new ru8(this, (byte) 1);
            ux8Var.c.getImageReceiver().l1 = (byte) 2;
            sx8 sx8Var32 = ux8Var.c;
            int i42 = xx8Var.n1;
            int i52 = xx8Var.o1;
            sx8Var32.t(i42, i42, i52, i52);
            ux8Var.c.setTag(Integer.valueOf(i2));
            return ux8Var;
        }
        ne0 ne0Var = this.g;
        Drawable t = ne0Var == null ? null : ne0Var.getImageReceiver().t();
        if (t instanceof km) {
            km kmVar = (km) t;
            if (kmVar.s()) {
                ux8Var.c.setImageDrawable(t);
                kmVar.f(ux8Var.c);
                kmVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if (i3 >= 0 && i3 < arrayList.size() && arrayList.get(i3) != null) {
                    z = true;
                }
                if (z) {
                    SparseArray sparseArray3 = sparseArray;
                    ux8Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    sx8 sx8Var4 = ux8Var.c;
                    if (sx8Var4.I == null) {
                        sx8Var4.I = new RadialProgress2(sx8Var4, null);
                        RadialProgress2 radialProgress2 = ux8Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        ux8Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, ux8Var.c.I);
                    }
                    if (xx8Var.h1) {
                        xx8Var.invalidate();
                    } else {
                        xx8Var.postInvalidateOnAnimation();
                    }
                }
                ux8Var.c.getImageReceiver().h1 = new ru8(this, (byte) 1);
                ux8Var.c.getImageReceiver().l1 = (byte) 2;
                sx8 sx8Var322 = ux8Var.c;
                int i422 = xx8Var.n1;
                int i522 = xx8Var.o1;
                sx8Var322.t(i422, i422, i522, i522);
                ux8Var.c.setTag(Integer.valueOf(i2));
                return ux8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            iq5 iq5Var5 = (iq5) arrayList6.get(i3);
            ux8Var.c.M = iq5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!xx8Var.K0 || iq5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (iq5Var5.p == 2) {
                    str = "avatar";
                    iq5 iq5Var6 = (iq5) arrayList4.get(i3);
                    ne0 ne0Var2 = this.g;
                    i2 = k;
                    n = (ne0Var2 == null && xx8Var.f1) ? ne0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(xx8Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        sx8 sx8Var5 = ux8Var.c;
                        iq5 iq5Var7 = (iq5) arrayList6.get(i3);
                        iq5 iq5Var8 = (iq5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        sx8Var5.getClass();
                        sx8Var5.a.Y(iq5Var7, str, iq5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        sx8Var5.f();
                    } else if (xx8Var.L0 == null) {
                        sx8 sx8Var6 = ux8Var.c;
                        pic picVar2 = (pic) arrayList5.get(i3);
                        iq5 iq5Var9 = (iq5) arrayList6.get(i3);
                        iq5 iq5Var10 = (iq5) arrayList3.get(i3);
                        iq5 iq5Var11 = xx8Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = sx8Var6.a;
                        if (picVar2 != null) {
                            imageReceiver2.g0(picVar2);
                        } else {
                            imageReceiver2.Y(iq5Var9, str, iq5Var10, null, iq5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        sx8Var6.f();
                    } else {
                        String str4 = (iq5Var6 == null || !(iq5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        sx8 sx8Var7 = ux8Var.c;
                        pic picVar3 = (pic) arrayList5.get(i3);
                        iq5 iq5Var12 = (iq5) arrayList3.get(i3);
                        iq5 iq5Var13 = (iq5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = sx8Var7.a;
                        if (picVar3 != null) {
                            imageReceiver3.g0(picVar3);
                        } else {
                            imageReceiver3.Y(iq5Var5, null, iq5Var12, null, iq5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        sx8Var7.f();
                    }
                    z = z2;
                    if (i3 >= 0) {
                        z = true;
                    }
                    if (z) {
                    }
                    ux8Var.c.getImageReceiver().h1 = new ru8(this, (byte) 1);
                    ux8Var.c.getImageReceiver().l1 = (byte) 2;
                    sx8 sx8Var3222 = ux8Var.c;
                    int i4222 = xx8Var.n1;
                    int i5222 = xx8Var.o1;
                    sx8Var3222.t(i4222, i4222, i5222, i5222);
                    ux8Var.c.setTag(Integer.valueOf(i2));
                    return ux8Var;
                }
            }
            str = null;
            iq5 iq5Var62 = (iq5) arrayList4.get(i3);
            ne0 ne0Var22 = this.g;
            i2 = k;
            if (ne0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(xx8Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (xx8Var.L0 == null) {
            }
            z = z2;
            if (i3 >= 0) {
            }
            if (z) {
            }
            ux8Var.c.getImageReceiver().h1 = new ru8(this, (byte) 1);
            ux8Var.c.getImageReceiver().l1 = (byte) 2;
            sx8 sx8Var32222 = ux8Var.c;
            int i42222 = xx8Var.n1;
            int i52222 = xx8Var.o1;
            sx8Var32222.t(i42222, i42222, i52222, i52222);
            ux8Var.c.setTag(Integer.valueOf(i2));
            return ux8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if (i3 >= 0) {
        }
        if (z) {
        }
        ux8Var.c.getImageReceiver().h1 = new ru8(this, (byte) 1);
        ux8Var.c.getImageReceiver().l1 = (byte) 2;
        sx8 sx8Var322222 = ux8Var.c;
        int i422222 = xx8Var.n1;
        int i522222 = xx8Var.o1;
        sx8Var322222.t(i422222, i422222, i522222, i522222);
        ux8Var.c.setTag(Integer.valueOf(i2));
        return ux8Var;
    }

    @Override // dz7
    public final boolean f(View view, Object obj) {
        ux8 ux8Var = (ux8) obj;
        return ux8Var.a ? view == ux8Var.b : view == ux8Var.c;
    }

    @Override // dz7
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((ne0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        xx8 xx8Var = this.h;
        int size = xx8Var.Y0.size();
        if (xx8Var.j1) {
            size++;
        }
        of7 of7Var = xx8Var.T0;
        int max = Math.max(of7Var == null ? 0 : of7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new ux8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // ij2
    public final int j() {
        xx8 xx8Var = this.h;
        int size = xx8Var.Y0.size();
        if (xx8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return xx8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
