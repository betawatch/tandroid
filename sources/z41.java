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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z41 implements v77, fpd {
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
    public z41(ev7 ev7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        uj6 uj6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = ev7Var;
        Context context = ev7Var.a;
        ArrayList arrayList3 = ev7Var.G;
        ArrayList arrayList4 = ev7Var.c;
        ArrayList arrayList5 = ev7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = aw5.a(context, ev7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = ev7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(ev7Var.e).setContentText(ev7Var.f).setContentInfo(null).setContentIntent(ev7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(ev7Var.i).setProgress(ev7Var.n, ev7Var.o, ev7Var.p);
        IconCompat iconCompat = ev7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : pye.a(iconCompat, context));
        builder.setSubText(ev7Var.m).setUsesChronometer(false).setPriority(ev7Var.j);
        ArrayList arrayList6 = ev7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            tu7 tu7Var = (tu7) obj;
            IconCompat a = tu7Var.a();
            byte b = tu7Var.f;
            boolean z = tu7Var.d;
            Bundle bundle = tu7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? pye.a(a, context2) : context2, tu7Var.h, tu7Var.i);
            nh9[] nh9VarArr = tu7Var.c;
            if (nh9VarArr != null) {
                RemoteInput[] a2 = nh9.a(nh9VarArr);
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
                fp.A(builder2, b);
            }
            if (i7 >= 29) {
                sd.s(builder2);
            }
            if (i7 >= 31) {
                ez.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", tu7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = ev7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(ev7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(ev7Var.t);
        ((Notification.Builder) this.c).setGroup(ev7Var.q);
        ((Notification.Builder) this.c).setSortKey(ev7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(ev7Var.r);
        this.a = ev7Var.C;
        ((Notification.Builder) this.c).setCategory(ev7Var.u);
        ((Notification.Builder) this.c).setColor(ev7Var.w);
        ((Notification.Builder) this.c).setVisibility(ev7Var.x);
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
                    me8 me8Var = (me8) obj2;
                    CharSequence charSequence = me8Var.a;
                    String str2 = me8Var.c;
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
                    qt qtVar = new qt(arrayList3.size() + arrayList2.size());
                    qtVar.addAll(arrayList2);
                    qtVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(qtVar);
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
            Bundle bundle4 = ev7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                ev7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                tu7 tu7Var2 = (tu7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = tu7Var2.a();
                Bundle bundle9 = tu7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", tu7Var2.h);
                bundle8.putParcelable("actionIntent", tu7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, tu7Var2.d);
                bundle8.putBundle("extras", bundle10);
                nh9[] nh9VarArr2 = tu7Var2.c;
                if (nh9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[nh9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < nh9VarArr2.length) {
                        nh9 nh9Var = nh9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        nh9Var.getClass();
                        nh9[] nh9VarArr3 = nh9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", nh9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", nh9Var.b);
                        HashSet hashSet = nh9Var.c;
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
                        nh9VarArr2 = nh9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", tu7Var2.e);
                bundle8.putInt("semanticAction", tu7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = ev7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                ev7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(ev7Var.v);
            ui0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            aw5.h((Notification.Builder) this.c);
            aw5.j((Notification.Builder) this.c);
            aw5.k((Notification.Builder) this.c, ev7Var.z);
            aw5.l((Notification.Builder) this.c, ev7Var.B);
            aw5.i((Notification.Builder) this.c, ev7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(ev7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        me8 me8Var2 = (me8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        me8Var2.getClass();
                        fp.a(builder3, fp.G(me8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                sd.p((Notification.Builder) this.c, ev7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                cv7 cv7Var = ev7Var.E;
                if (cv7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = bv7.a(cv7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = av7.a(cv7Var);
                    }
                    sd.r(builder4, bubbleMetadata2);
                    uj6Var = ev7Var.A;
                    if (uj6Var == null) {
                        sd.v((Notification.Builder) this.c, uj6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                sd.r(builder4, bubbleMetadata2);
                uj6Var = ev7Var.A;
                if (uj6Var == null) {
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

    @Override // v77
    public final boolean a() {
        return true;
    }

    @Override // v77
    public final void b(zta ztaVar, t7 t7Var) {
        this.a = ztaVar != null;
    }

    @Override // v77
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // fpd
    public final ArrayList d(vv5 vv5Var) {
        Bitmap createBitmap;
        if (((s0e) this.e) == null) {
            zzb();
        }
        if (((s0e) this.e) == null) {
            throw new am7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = vv5Var.a;
        f5f.h(bitmap);
        int i = vv5Var.d;
        int i2 = vv5Var.b;
        int i3 = vv5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            s0e s0eVar = (s0e) this.e;
            f5f.h(s0eVar);
            hy7 hy7Var = new hy7(createBitmap);
            Parcel R = s0eVar.R();
            int i4 = lud.a;
            R.writeStrongBinder(hy7Var);
            R.writeInt(1);
            int r = i7f.r(R, 20293);
            i7f.q(R, 2, 4);
            R.writeInt(-1);
            i7f.s(R, r);
            Parcel T = s0eVar.T(R, 1);
            qpe[] qpeVarArr = (qpe[]) T.createTypedArray(qpe.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (qpe qpeVar : qpeVarArr) {
                arrayList.add(new ur5(qpeVar.c, qpeVar.d, qpeVar.b, qpeVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new am7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // v77
    public final boolean e() {
        return false;
    }

    @Override // v77
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // v77
    public final boolean g() {
        return true;
    }

    @Override // v77
    public final int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = (xm0) ((p05) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override // v77
    public final jm0 getButtonsGlassColorProvider() {
        return (p05) this.d;
    }

    @Override // v77
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // v77
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // v77
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // v77
    public final jm0 getMenuGlassColorProvider() {
        return (p05) this.d;
    }

    @Override // v77
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // v77
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // v77
    public final ewb getMenuResourcesProvider() {
        return ((q05) this.e).d;
    }

    @Override // v77
    public final int getMenuRise() {
        return 0;
    }

    @Override // v77
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // v77
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // v77
    public final View getMenuView() {
        return null;
    }

    @Override // v77
    public final zta getOpenMenuOverlay() {
        if (this.a) {
            return (zta) this.c;
        }
        return null;
    }

    @Override // v77
    public final boolean h() {
        return true;
    }

    @Override // v77
    public final boolean i() {
        return false;
    }

    @Override // v77
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // v77
    public final rm0 k(zta ztaVar) {
        rm0 c = ((q05) this.e).c.e.c(ztaVar, null, false);
        c.q((p05) this.d);
        zr8.r(c, am.M(14.0f), 6.0f);
        return c;
    }

    @Override // v77
    public final boolean l() {
        return false;
    }

    @Override // v77
    public final void setMenuGlassFrostedProgress(float f2) {
        t45 t45Var = ((q05) this.e).c.f;
        if (t45Var != null) {
            t45Var.j(f2);
        }
        ((p05) this.d).a = f2;
    }

    @Override // fpd
    public final void zzb() {
        nje v6eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((s0e) this.e) == null) {
            try {
                IBinder b = fv3.c(context, fv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = dce.b;
                if (b == null) {
                    v6eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    v6eVar = queryLocalInterface instanceof nje ? (nje) queryLocalInterface : new v6e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                s0e Z = ((v6e) v6eVar).Z(new hy7(context), (d0f) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                g18.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new am7("Failed to create legacy image labeler.", e);
            } catch (cv3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new am7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                g18.a(context);
                this.a = true;
            }
        }
    }

    @Override // fpd
    public final void zzc() {
        s0e s0eVar = (s0e) this.e;
        if (s0eVar != null) {
            try {
                s0eVar.V(s0eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, xr5 xr5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new d0f(1, -1, xr5Var.a, 1);
        m55.b.getClass();
        this.d = f65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(la4 la4Var, sr4 sr4Var, d1c d1cVar, rrf rrfVar, boolean z) {
        this.b = la4Var;
        this.c = sr4Var;
        this.d = d1cVar;
        this.e = rrfVar;
        this.a = z;
    }

    public z41(q05 q05Var, LinearLayout linearLayout, zta ztaVar) {
        this.e = q05Var;
        this.d = new p05(o2e.l(q05Var.d));
        this.b = linearLayout;
        this.c = ztaVar;
    }
}
