// default package

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z41 implements q87, xqd {
    public static final e31 f = new e31();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z41(bw7 bw7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        qk6 qk6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = bw7Var;
        Context context = bw7Var.a;
        ArrayList arrayList3 = bw7Var.G;
        ArrayList arrayList4 = bw7Var.c;
        ArrayList arrayList5 = bw7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = ww5.a(context, bw7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = bw7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(bw7Var.e).setContentText(bw7Var.f).setContentInfo(null).setContentIntent(bw7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(bw7Var.i).setProgress(bw7Var.n, bw7Var.o, bw7Var.p);
        IconCompat iconCompat = bw7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : j0f.a(iconCompat, context));
        builder.setSubText(bw7Var.m).setUsesChronometer(false).setPriority(bw7Var.j);
        ArrayList arrayList6 = bw7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            qv7 qv7Var = (qv7) obj;
            IconCompat a = qv7Var.a();
            byte b = qv7Var.f;
            boolean z = qv7Var.d;
            Bundle bundle = qv7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? j0f.a(a, context2) : context2, qv7Var.h, qv7Var.i);
            pi9[] pi9VarArr = qv7Var.c;
            if (pi9VarArr != null) {
                RemoteInput[] a2 = pi9.a(pi9VarArr);
                int length = a2.length;
                int i6 = 0;
                while (i6 < length) {
                    RemoteInput[] remoteInputArr = a2;
                    builder2.addRemoteInput(remoteInputArr[i6]);
                    i6++;
                    a2 = remoteInputArr;
                }
            }
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 24) {
                ui0.m(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                gp.A(builder2, b);
            }
            if (i7 >= 29) {
                td.s(builder2);
            }
            if (i7 >= 31) {
                fz.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", qv7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = bw7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(bw7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(bw7Var.t);
        ((Notification.Builder) this.c).setGroup(bw7Var.q);
        ((Notification.Builder) this.c).setSortKey(bw7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(bw7Var.r);
        this.a = bw7Var.C;
        ((Notification.Builder) this.c).setCategory(bw7Var.u);
        ((Notification.Builder) this.c).setColor(bw7Var.w);
        ((Notification.Builder) this.c).setVisibility(bw7Var.x);
        ((Notification.Builder) this.c).setPublicVersion(null);
        ((Notification.Builder) this.c).setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList4 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList4.size());
                int size2 = arrayList4.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj2 = arrayList4.get(i8);
                    i8++;
                    of8 of8Var = (of8) obj2;
                    CharSequence charSequence = of8Var.a;
                    String str2 = of8Var.c;
                    if (str2 == null) {
                        if (charSequence != null) {
                            str2 = "name:" + ((Object) charSequence);
                        } else {
                            str2 = "";
                        }
                    }
                    arrayList2.add(str2);
                }
            }
            if (arrayList2 != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList2;
                } else {
                    rt rtVar = new rt(arrayList3.size() + arrayList2.size());
                    rtVar.addAll(arrayList2);
                    rtVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(rtVar);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList3.get(i9);
                i9++;
                ((Notification.Builder) this.c).addPerson((String) obj3);
            }
        }
        if (arrayList5.size() > 0) {
            Bundle bundle4 = bw7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                bw7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                qv7 qv7Var2 = (qv7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = qv7Var2.a();
                Bundle bundle9 = qv7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", qv7Var2.h);
                bundle8.putParcelable("actionIntent", qv7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, qv7Var2.d);
                bundle8.putBundle("extras", bundle10);
                pi9[] pi9VarArr2 = qv7Var2.c;
                if (pi9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[pi9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < pi9VarArr2.length) {
                        pi9 pi9Var = pi9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        pi9Var.getClass();
                        pi9[] pi9VarArr3 = pi9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", pi9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", pi9Var.b);
                        HashSet hashSet = pi9Var.c;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList8 = new ArrayList<>(hashSet.size());
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                arrayList8.add((String) it.next());
                            }
                            bundle11.putStringArrayList("allowedDataTypes", arrayList8);
                        }
                        bundleArr[i12] = bundle11;
                        i11 = i12 + 1;
                        pi9VarArr2 = pi9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", qv7Var2.e);
                bundle8.putInt("semanticAction", qv7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = bw7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                bw7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(bw7Var.v);
            ui0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            ww5.h((Notification.Builder) this.c);
            ww5.j((Notification.Builder) this.c);
            ww5.k((Notification.Builder) this.c, bw7Var.z);
            ww5.l((Notification.Builder) this.c, bw7Var.B);
            ww5.i((Notification.Builder) this.c, bw7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(bw7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        of8 of8Var2 = (of8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        of8Var2.getClass();
                        gp.a(builder3, gp.G(of8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                td.p((Notification.Builder) this.c, bw7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                zv7 zv7Var = bw7Var.E;
                if (zv7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = yv7.a(zv7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = xv7.a(zv7Var);
                    }
                    td.r(builder4, bubbleMetadata2);
                    qk6Var = bw7Var.A;
                    if (qk6Var == null) {
                        td.v((Notification.Builder) this.c, qk6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                td.r(builder4, bubbleMetadata2);
                qk6Var = bw7Var.A;
                if (qk6Var == null) {
                }
            }
        }
        i = 0;
        bubbleMetadata = null;
        if (i13 >= 28) {
        }
        i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
        }
    }

    public static void m(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // q87
    public final boolean a() {
        return true;
    }

    @Override // q87
    public final void b(hva hvaVar, t7 t7Var) {
        this.a = hvaVar != null;
    }

    @Override // q87
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // xqd
    public final ArrayList d(qw5 qw5Var) {
        Bitmap createBitmap;
        if (((k2e) this.e) == null) {
            zzb();
        }
        if (((k2e) this.e) == null) {
            throw new xm7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = qw5Var.a;
        z6f.h(bitmap);
        int i = qw5Var.d;
        int i2 = qw5Var.b;
        int i3 = qw5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            k2e k2eVar = (k2e) this.e;
            z6f.h(k2eVar);
            ez7 ez7Var = new ez7(createBitmap);
            Parcel R = k2eVar.R();
            int i4 = cwd.a;
            R.writeStrongBinder(ez7Var);
            R.writeInt(1);
            int r = c9f.r(R, 20293);
            c9f.q(R, 2, 4);
            R.writeInt(-1);
            c9f.s(R, r);
            Parcel T = k2eVar.T(R, 1);
            jre[] jreVarArr = (jre[]) T.createTypedArray(jre.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (jre jreVar : jreVarArr) {
                arrayList.add(new ps5(jreVar.c, jreVar.d, jreVar.b, jreVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new xm7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // q87
    public final boolean e() {
        return false;
    }

    @Override // q87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // q87
    public final boolean g() {
        return true;
    }

    @Override // q87
    public final int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = (xm0) ((f15) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override // q87
    public final jm0 getButtonsGlassColorProvider() {
        return (f15) this.d;
    }

    @Override // q87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // q87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // q87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // q87
    public final jm0 getMenuGlassColorProvider() {
        return (f15) this.d;
    }

    @Override // q87
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // q87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // q87
    public final rxb getMenuResourcesProvider() {
        return ((g15) this.e).d;
    }

    @Override // q87
    public final int getMenuRise() {
        return 0;
    }

    @Override // q87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // q87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // q87
    public final View getMenuView() {
        return null;
    }

    @Override // q87
    public final hva getOpenMenuOverlay() {
        if (this.a) {
            return (hva) this.c;
        }
        return null;
    }

    @Override // q87
    public final boolean h() {
        return true;
    }

    @Override // q87
    public final boolean i() {
        return false;
    }

    @Override // q87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // q87
    public final rm0 k(hva hvaVar) {
        rm0 c = ((g15) this.e).c.e.c(hvaVar, null, false);
        c.q((f15) this.d);
        zs8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override // q87
    public final boolean l() {
        return false;
    }

    @Override // q87
    public final void setMenuGlassFrostedProgress(float f2) {
        h55 h55Var = ((g15) this.e).c.f;
        if (h55Var != null) {
            h55Var.j(f2);
        }
        ((f15) this.d).a = f2;
    }

    @Override // xqd
    public final void zzb() {
        fle n8eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((k2e) this.e) == null) {
            try {
                IBinder b = tv3.c(context, tv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = vde.b;
                if (b == null) {
                    n8eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    n8eVar = queryLocalInterface instanceof fle ? (fle) queryLocalInterface : new n8e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                k2e Z = ((n8e) n8eVar).Z(new ez7(context), (w1f) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                i28.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new xm7("Failed to create legacy image labeler.", e);
            } catch (qv3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new xm7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                i28.a(context);
                this.a = true;
            }
        }
    }

    @Override // xqd
    public final void zzc() {
        k2e k2eVar = (k2e) this.e;
        if (k2eVar != null) {
            try {
                k2eVar.V(k2eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, ss5 ss5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new w1f(1, -1, ss5Var.a, 1);
        c65.b.getClass();
        this.d = v65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(za4 za4Var, fs4 fs4Var, u2c u2cVar, ktf ktfVar, boolean z) {
        this.b = za4Var;
        this.c = fs4Var;
        this.d = u2cVar;
        this.e = ktfVar;
        this.a = z;
    }

    public z41(g15 g15Var, LinearLayout linearLayout, hva hvaVar) {
        this.e = g15Var;
        this.d = new f15(g4e.l(g15Var.d));
        this.b = linearLayout;
        this.c = hvaVar;
    }
}
