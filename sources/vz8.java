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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vz8 extends vj2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public bf0 g;
    public final /* synthetic */ wz8 h;

    public vz8(wz8 wz8Var, Context context, yw8 yw8Var) {
        this.h = wz8Var;
        this.e = context;
        this.g = yw8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // a18
    public final void a(vpc vpcVar, Object obj) {
        tz8 tz8Var = (tz8) obj;
        View view = tz8Var.b;
        if (view != null) {
            vpcVar.removeView(view);
        }
        if (tz8Var.a) {
            return;
        }
        rz8 rz8Var = tz8Var.c;
        if (rz8Var.getImageReceiver().n0 != null) {
            Drawable t = rz8Var.getImageReceiver().t();
            if (t instanceof tm) {
                ((tm) t).w(rz8Var);
            }
        }
        rz8Var.setRoundRadius(0);
        vpcVar.removeView(rz8Var);
        rz8Var.getImageReceiver().c();
    }

    @Override // a18
    public final int b() {
        return this.c.size();
    }

    @Override // a18
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((tz8) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // a18
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // a18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(vpc vpcVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        tz8 tz8Var = (tz8) this.c.get(i);
        int k = k(i);
        wz8 wz8Var = this.h;
        boolean z3 = wz8Var.j1;
        SparseArray sparseArray2 = wz8Var.e1;
        ArrayList arrayList = wz8Var.c1;
        ArrayList arrayList2 = wz8Var.b1;
        ArrayList arrayList3 = wz8Var.Y0;
        ArrayList arrayList4 = wz8Var.Z0;
        ArrayList arrayList5 = wz8Var.a1;
        ArrayList arrayList6 = wz8Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            tz8Var.a = true;
            uz8 uz8Var = tz8Var.b;
            if (uz8Var == null) {
                uz8Var = new uz8(context);
                tz8Var.b = uz8Var;
            }
            if (uz8Var.getParent() == null) {
                vpcVar.addView(tz8Var.b);
            }
            return tz8Var;
        }
        tz8Var.a = false;
        uz8 uz8Var2 = tz8Var.b;
        if (uz8Var2 != null && uz8Var2.getParent() != null) {
            vpcVar.removeView(tz8Var.b);
        }
        if (tz8Var.c == null) {
            rz8 rz8Var = new rz8(wz8Var, context, i, this.f);
            tz8Var.c = rz8Var;
            this.d.set(i, rz8Var);
        }
        if (tz8Var.c.getParent() == null) {
            vpcVar.addView(tz8Var.c);
        }
        tz8Var.c.getImageReceiver().x0 = true;
        int i3 = wz8Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                lr5 lr5Var = (lr5) arrayList6.get(i3);
                tz8Var.c.M = lr5Var != null;
                z = arrayList5.get(i3) == null;
                lr5 lr5Var2 = (lr5) arrayList4.get(i3);
                String str2 = (lr5Var2 == null || !(lr5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + wz8Var.F0;
                rz8 rz8Var2 = tz8Var.c;
                ykc ykcVar = (ykc) arrayList5.get(i3);
                lr5 lr5Var3 = (lr5) arrayList3.get(i3);
                lr5 lr5Var4 = (lr5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = rz8Var2.a;
                if (ykcVar != null) {
                    imageReceiver.g0(ykcVar);
                } else {
                    imageReceiver.Y(lr5Var, null, lr5Var3, null, lr5Var4, str2, null, intValue, null, str3, 1);
                }
                rz8Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                tz8Var.c.getImageReceiver().h1 = new ct8(this, (byte) 2);
                tz8Var.c.getImageReceiver().l1 = (byte) 2;
                rz8 rz8Var3 = tz8Var.c;
                int i4 = wz8Var.n1;
                int i5 = wz8Var.o1;
                rz8Var3.t(i4, i4, i5, i5);
                tz8Var.c.setTag(Integer.valueOf(i2));
                return tz8Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            tz8Var.c.getImageReceiver().h1 = new ct8(this, (byte) 2);
            tz8Var.c.getImageReceiver().l1 = (byte) 2;
            rz8 rz8Var32 = tz8Var.c;
            int i42 = wz8Var.n1;
            int i52 = wz8Var.o1;
            rz8Var32.t(i42, i42, i52, i52);
            tz8Var.c.setTag(Integer.valueOf(i2));
            return tz8Var;
        }
        bf0 bf0Var = this.g;
        Drawable t = bf0Var == null ? null : bf0Var.getImageReceiver().t();
        if (t instanceof tm) {
            tm tmVar = (tm) t;
            if (tmVar.s()) {
                tz8Var.c.setImageDrawable(t);
                tmVar.f(tz8Var.c);
                tmVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    tz8Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    rz8 rz8Var4 = tz8Var.c;
                    if (rz8Var4.I == null) {
                        rz8Var4.I = new RadialProgress2(rz8Var4, null);
                        RadialProgress2 radialProgress2 = tz8Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        tz8Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, tz8Var.c.I);
                    }
                    if (wz8Var.h1) {
                        wz8Var.invalidate();
                    } else {
                        wz8Var.postInvalidateOnAnimation();
                    }
                }
                tz8Var.c.getImageReceiver().h1 = new ct8(this, (byte) 2);
                tz8Var.c.getImageReceiver().l1 = (byte) 2;
                rz8 rz8Var322 = tz8Var.c;
                int i422 = wz8Var.n1;
                int i522 = wz8Var.o1;
                rz8Var322.t(i422, i422, i522, i522);
                tz8Var.c.setTag(Integer.valueOf(i2));
                return tz8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            lr5 lr5Var5 = (lr5) arrayList6.get(i3);
            tz8Var.c.M = lr5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!wz8Var.K0 || lr5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (lr5Var5.p == 2) {
                    str = "avatar";
                    lr5 lr5Var6 = (lr5) arrayList4.get(i3);
                    bf0 bf0Var2 = this.g;
                    i2 = k;
                    n = (bf0Var2 == null && wz8Var.f1) ? bf0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(wz8Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        rz8 rz8Var5 = tz8Var.c;
                        lr5 lr5Var7 = (lr5) arrayList6.get(i3);
                        lr5 lr5Var8 = (lr5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        rz8Var5.getClass();
                        rz8Var5.a.Y(lr5Var7, str, lr5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        rz8Var5.f();
                    } else if (wz8Var.L0 == null) {
                        rz8 rz8Var6 = tz8Var.c;
                        ykc ykcVar2 = (ykc) arrayList5.get(i3);
                        lr5 lr5Var9 = (lr5) arrayList6.get(i3);
                        lr5 lr5Var10 = (lr5) arrayList3.get(i3);
                        lr5 lr5Var11 = wz8Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = rz8Var6.a;
                        if (ykcVar2 != null) {
                            imageReceiver2.g0(ykcVar2);
                        } else {
                            imageReceiver2.Y(lr5Var9, str, lr5Var10, null, lr5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        rz8Var6.f();
                    } else {
                        String str4 = (lr5Var6 == null || !(lr5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        rz8 rz8Var7 = tz8Var.c;
                        ykc ykcVar3 = (ykc) arrayList5.get(i3);
                        lr5 lr5Var12 = (lr5) arrayList3.get(i3);
                        lr5 lr5Var13 = (lr5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = rz8Var7.a;
                        if (ykcVar3 != null) {
                            imageReceiver3.g0(ykcVar3);
                        } else {
                            imageReceiver3.Y(lr5Var5, null, lr5Var12, null, lr5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        rz8Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    tz8Var.c.getImageReceiver().h1 = new ct8(this, (byte) 2);
                    tz8Var.c.getImageReceiver().l1 = (byte) 2;
                    rz8 rz8Var3222 = tz8Var.c;
                    int i4222 = wz8Var.n1;
                    int i5222 = wz8Var.o1;
                    rz8Var3222.t(i4222, i4222, i5222, i5222);
                    tz8Var.c.setTag(Integer.valueOf(i2));
                    return tz8Var;
                }
            }
            str = null;
            lr5 lr5Var62 = (lr5) arrayList4.get(i3);
            bf0 bf0Var22 = this.g;
            i2 = k;
            if (bf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(wz8Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (wz8Var.L0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            tz8Var.c.getImageReceiver().h1 = new ct8(this, (byte) 2);
            tz8Var.c.getImageReceiver().l1 = (byte) 2;
            rz8 rz8Var32222 = tz8Var.c;
            int i42222 = wz8Var.n1;
            int i52222 = wz8Var.o1;
            rz8Var32222.t(i42222, i42222, i52222, i52222);
            tz8Var.c.setTag(Integer.valueOf(i2));
            return tz8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        tz8Var.c.getImageReceiver().h1 = new ct8(this, (byte) 2);
        tz8Var.c.getImageReceiver().l1 = (byte) 2;
        rz8 rz8Var322222 = tz8Var.c;
        int i422222 = wz8Var.n1;
        int i522222 = wz8Var.o1;
        rz8Var322222.t(i422222, i422222, i522222, i522222);
        tz8Var.c.setTag(Integer.valueOf(i2));
        return tz8Var;
    }

    @Override // a18
    public final boolean f(View view, Object obj) {
        tz8 tz8Var = (tz8) obj;
        return tz8Var.a ? view == tz8Var.b : view == tz8Var.c;
    }

    @Override // a18
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((bf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        wz8 wz8Var = this.h;
        int size = wz8Var.Y0.size();
        if (wz8Var.j1) {
            size++;
        }
        tg7 tg7Var = wz8Var.T0;
        int max = Math.max(tg7Var == null ? 0 : tg7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new tz8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // vj2
    public final int j() {
        wz8 wz8Var = this.h;
        int size = wz8Var.Y0.size();
        if (wz8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return wz8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
