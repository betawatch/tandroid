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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class w41 implements y57, epg {
    public static final d31 f = new d31();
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
    public w41(jt7 jt7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        zh6 zh6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = jt7Var;
        Context context = jt7Var.a;
        ArrayList arrayList3 = jt7Var.G;
        ArrayList arrayList4 = jt7Var.c;
        ArrayList arrayList5 = jt7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = yt5.a(context, jt7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = jt7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(jt7Var.e).setContentText(jt7Var.f).setContentInfo(null).setContentIntent(jt7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(jt7Var.i).setProgress(jt7Var.n, jt7Var.o, jt7Var.p);
        IconCompat iconCompat = jt7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : m0i.a(iconCompat, context));
        builder.setSubText(jt7Var.m).setUsesChronometer(false).setPriority(jt7Var.j);
        ArrayList arrayList6 = jt7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            ys7 ys7Var = (ys7) obj;
            IconCompat a = ys7Var.a();
            byte b = ys7Var.f;
            boolean z = ys7Var.d;
            Bundle bundle = ys7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? m0i.a(a, context2) : context2, ys7Var.h, ys7Var.i);
            ge9[] ge9VarArr = ys7Var.c;
            if (ge9VarArr != null) {
                RemoteInput[] a2 = ge9.a(ge9VarArr);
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
                ej0.o(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                up.C(builder2, b);
            }
            if (i7 >= 29) {
                re.A(builder2);
            }
            if (i7 >= 31) {
                rz.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", ys7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = jt7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(jt7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(jt7Var.t);
        ((Notification.Builder) this.c).setGroup(jt7Var.q);
        ((Notification.Builder) this.c).setSortKey(jt7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(jt7Var.r);
        this.a = jt7Var.C;
        ((Notification.Builder) this.c).setCategory(jt7Var.u);
        ((Notification.Builder) this.c).setColor(jt7Var.w);
        ((Notification.Builder) this.c).setVisibility(jt7Var.x);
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
                    kc8 kc8Var = (kc8) obj2;
                    CharSequence charSequence = kc8Var.a;
                    String str2 = kc8Var.c;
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
                    eu euVar = new eu(arrayList3.size() + arrayList2.size());
                    euVar.addAll(arrayList2);
                    euVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(euVar);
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
            Bundle bundle4 = jt7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                jt7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                ys7 ys7Var2 = (ys7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = ys7Var2.a();
                Bundle bundle9 = ys7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", ys7Var2.h);
                bundle8.putParcelable("actionIntent", ys7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, ys7Var2.d);
                bundle8.putBundle("extras", bundle10);
                ge9[] ge9VarArr2 = ys7Var2.c;
                if (ge9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[ge9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < ge9VarArr2.length) {
                        ge9 ge9Var = ge9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        ge9Var.getClass();
                        ge9[] ge9VarArr3 = ge9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", ge9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", ge9Var.b);
                        HashSet hashSet = ge9Var.c;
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
                        ge9VarArr2 = ge9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", ys7Var2.e);
                bundle8.putInt("semanticAction", ys7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = jt7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                jt7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(jt7Var.v);
            ej0.p((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            yt5.h((Notification.Builder) this.c);
            yt5.j((Notification.Builder) this.c);
            yt5.k((Notification.Builder) this.c, jt7Var.z);
            yt5.l((Notification.Builder) this.c, jt7Var.B);
            yt5.i((Notification.Builder) this.c, jt7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(jt7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        kc8 kc8Var2 = (kc8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        kc8Var2.getClass();
                        up.a(builder3, up.I(kc8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                re.x((Notification.Builder) this.c, jt7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                ht7 ht7Var = jt7Var.E;
                if (ht7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = gt7.a(ht7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = ft7.a(ht7Var);
                    }
                    re.z(builder4, bubbleMetadata2);
                    zh6Var = jt7Var.A;
                    if (zh6Var == null) {
                        re.E((Notification.Builder) this.c, zh6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                re.z(builder4, bubbleMetadata2);
                zh6Var = jt7Var.A;
                if (zh6Var == null) {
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

    public static void o(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // y57
    public final boolean a() {
        return true;
    }

    @Override // y57
    public final void b(yoa yoaVar, t7 t7Var) {
        this.a = yoaVar != null;
    }

    @Override // y57
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // y57
    public final boolean d() {
        return false;
    }

    @Override // epg
    public final ArrayList e(rt5 rt5Var) {
        Bitmap createBitmap;
        if (((p0h) this.e) == null) {
            zzb();
        }
        if (((p0h) this.e) == null) {
            throw new yj7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = rt5Var.a;
        z6i.h(bitmap);
        int i = rt5Var.d;
        int i2 = rt5Var.b;
        int i3 = rt5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            p0h p0hVar = (p0h) this.e;
            z6i.h(p0hVar);
            nw7 nw7Var = new nw7(createBitmap);
            Parcel R = p0hVar.R();
            int i4 = kug.a;
            R.writeStrongBinder(nw7Var);
            R.writeInt(1);
            int r = o8i.r(R, 20293);
            o8i.q(R, 2, 4);
            R.writeInt(-1);
            o8i.s(R, r);
            Parcel T = p0hVar.T(R, 1);
            mph[] mphVarArr = (mph[]) T.createTypedArray(mph.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (mph mphVar : mphVarArr) {
                arrayList.add(new tp5(mphVar.c, mphVar.d, mphVar.b, mphVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new yj7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // y57
    public final boolean f() {
        return false;
    }

    @Override // y57
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // y57
    public final int getButtonsGlassBackgroundColor() {
        hn0 hn0Var = (hn0) ((wz4) this.d).b;
        return hn0Var.a(hn0Var.e);
    }

    @Override // y57
    public final um0 getButtonsGlassColorProvider() {
        return (wz4) this.d;
    }

    @Override // y57
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // y57
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // y57
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // y57
    public final um0 getMenuGlassColorProvider() {
        return (wz4) this.d;
    }

    @Override // y57
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // y57
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y57
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // y57
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y57
    public final wue getMenuResourcesProvider() {
        return ((xz4) this.e).d;
    }

    @Override // y57
    public final int getMenuRise() {
        return 0;
    }

    @Override // y57
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // y57
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // y57
    public final View getMenuView() {
        return null;
    }

    @Override // y57
    public final yoa getOpenMenuOverlay() {
        if (this.a) {
            return (yoa) this.c;
        }
        return null;
    }

    @Override // y57
    public final boolean h() {
        return true;
    }

    @Override // y57
    public final boolean i() {
        return true;
    }

    @Override // y57
    public final /* synthetic */ float j(RectF rectF) {
        zo6.b(this, rectF);
        return 0.0f;
    }

    @Override // y57
    public final boolean k() {
        return false;
    }

    @Override // y57
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // y57
    public final cn0 m(yoa yoaVar) {
        cn0 c = ((xz4) this.e).c.e.c(yoaVar, null, false);
        c.q((wz4) this.d);
        qp8.s(c, pm.M(14.0f), 6.0f);
        return c;
    }

    @Override // y57
    public final boolean n() {
        return false;
    }

    @Override // y57
    public final void setMenuGlassFrostedProgress(float f2) {
        h45 h45Var = ((xz4) this.e).c.f;
        if (h45Var != null) {
            h45Var.l(f2);
        }
        ((wz4) this.d).a = f2;
    }

    @Override // epg
    public final void zzb() {
        kjh t6hVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((p0h) this.e) == null) {
            try {
                IBinder b = vu3.c(context, vu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = ach.b;
                if (b == null) {
                    t6hVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    t6hVar = queryLocalInterface instanceof kjh ? (kjh) queryLocalInterface : new t6h(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                p0h Z = ((t6h) t6hVar).Z(new nw7(context), (zzh) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                b08.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new yj7("Failed to create legacy image labeler.", e);
            } catch (su3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new yj7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                b08.a(context);
                this.a = true;
            }
        }
    }

    @Override // epg
    public final void zzc() {
        p0h p0hVar = (p0h) this.e;
        if (p0hVar != null) {
            try {
                p0hVar.V(p0hVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public w41(Context context, wp5 wp5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new zzh(1, -1, wp5Var.a, 1);
        b55.b.getClass();
        this.d = u55.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public w41(w94 w94Var, qq4 qq4Var, yze yzeVar, jri jriVar, boolean z) {
        this.b = w94Var;
        this.c = qq4Var;
        this.d = yzeVar;
        this.e = jriVar;
        this.a = z;
    }

    public w41(xz4 xz4Var, LinearLayout linearLayout, yoa yoaVar) {
        this.e = xz4Var;
        this.d = new wz4(u3h.m(xz4Var.d));
        this.b = linearLayout;
        this.c = yoaVar;
    }
}
