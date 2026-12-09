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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z41 implements h87, mpd {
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
    public z41(qv7 qv7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        vj6 vj6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = qv7Var;
        Context context = qv7Var.a;
        ArrayList arrayList3 = qv7Var.G;
        ArrayList arrayList4 = qv7Var.c;
        ArrayList arrayList5 = qv7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = cw5.a(context, qv7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = qv7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(qv7Var.e).setContentText(qv7Var.f).setContentInfo(null).setContentIntent(qv7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(qv7Var.i).setProgress(qv7Var.n, qv7Var.o, qv7Var.p);
        IconCompat iconCompat = qv7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : yye.a(iconCompat, context));
        builder.setSubText(qv7Var.m).setUsesChronometer(false).setPriority(qv7Var.j);
        ArrayList arrayList6 = qv7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            fv7 fv7Var = (fv7) obj;
            IconCompat a = fv7Var.a();
            byte b = fv7Var.f;
            boolean z = fv7Var.d;
            Bundle bundle = fv7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? yye.a(a, context2) : context2, fv7Var.h, fv7Var.i);
            wh9[] wh9VarArr = fv7Var.c;
            if (wh9VarArr != null) {
                RemoteInput[] a2 = wh9.a(wh9VarArr);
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
                ti0.m(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                fp.A(builder2, b);
            }
            if (i7 >= 29) {
                td.s(builder2);
            }
            if (i7 >= 31) {
                gz.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", fv7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = qv7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(qv7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(qv7Var.t);
        ((Notification.Builder) this.c).setGroup(qv7Var.q);
        ((Notification.Builder) this.c).setSortKey(qv7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(qv7Var.r);
        this.a = qv7Var.C;
        ((Notification.Builder) this.c).setCategory(qv7Var.u);
        ((Notification.Builder) this.c).setColor(qv7Var.w);
        ((Notification.Builder) this.c).setVisibility(qv7Var.x);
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
                    ve8 ve8Var = (ve8) obj2;
                    CharSequence charSequence = ve8Var.a;
                    String str2 = ve8Var.c;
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
            Bundle bundle4 = qv7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                qv7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                fv7 fv7Var2 = (fv7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = fv7Var2.a();
                Bundle bundle9 = fv7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", fv7Var2.h);
                bundle8.putParcelable("actionIntent", fv7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, fv7Var2.d);
                bundle8.putBundle("extras", bundle10);
                wh9[] wh9VarArr2 = fv7Var2.c;
                if (wh9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[wh9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < wh9VarArr2.length) {
                        wh9 wh9Var = wh9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        wh9Var.getClass();
                        wh9[] wh9VarArr3 = wh9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", wh9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", wh9Var.b);
                        HashSet hashSet = wh9Var.c;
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
                        wh9VarArr2 = wh9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", fv7Var2.e);
                bundle8.putInt("semanticAction", fv7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = qv7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                qv7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(qv7Var.v);
            ti0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            cw5.h((Notification.Builder) this.c);
            cw5.j((Notification.Builder) this.c);
            cw5.k((Notification.Builder) this.c, qv7Var.z);
            cw5.l((Notification.Builder) this.c, qv7Var.B);
            cw5.i((Notification.Builder) this.c, qv7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(qv7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        ve8 ve8Var2 = (ve8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        ve8Var2.getClass();
                        fp.a(builder3, fp.G(ve8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                td.p((Notification.Builder) this.c, qv7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                ov7 ov7Var = qv7Var.E;
                if (ov7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = nv7.a(ov7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = mv7.a(ov7Var);
                    }
                    td.r(builder4, bubbleMetadata2);
                    vj6Var = qv7Var.A;
                    if (vj6Var == null) {
                        td.v((Notification.Builder) this.c, vj6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                td.r(builder4, bubbleMetadata2);
                vj6Var = qv7Var.A;
                if (vj6Var == null) {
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

    @Override // h87
    public final boolean a() {
        return true;
    }

    @Override // h87
    public final void b(gua guaVar, t7 t7Var) {
        this.a = guaVar != null;
    }

    @Override // h87
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // mpd
    public final ArrayList d(wv5 wv5Var) {
        Bitmap createBitmap;
        if (((y0e) this.e) == null) {
            zzb();
        }
        if (((y0e) this.e) == null) {
            throw new nm7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = wv5Var.a;
        o5f.h(bitmap);
        int i = wv5Var.d;
        int i2 = wv5Var.b;
        int i3 = wv5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            y0e y0eVar = (y0e) this.e;
            o5f.h(y0eVar);
            uy7 uy7Var = new uy7(createBitmap);
            Parcel R = y0eVar.R();
            int i4 = rud.a;
            R.writeStrongBinder(uy7Var);
            R.writeInt(1);
            int r = r7f.r(R, 20293);
            r7f.q(R, 2, 4);
            R.writeInt(-1);
            r7f.s(R, r);
            Parcel T = y0eVar.T(R, 1);
            ype[] ypeVarArr = (ype[]) T.createTypedArray(ype.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (ype ypeVar : ypeVarArr) {
                arrayList.add(new vr5(ypeVar.c, ypeVar.d, ypeVar.b, ypeVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new nm7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // h87
    public final boolean e() {
        return false;
    }

    @Override // h87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // h87
    public final boolean g() {
        return true;
    }

    @Override // h87
    public final int getButtonsGlassBackgroundColor() {
        wm0 wm0Var = (wm0) ((p05) this.d).b;
        return wm0Var.a(wm0Var.e);
    }

    @Override // h87
    public final im0 getButtonsGlassColorProvider() {
        return (p05) this.d;
    }

    @Override // h87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // h87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // h87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // h87
    public final im0 getMenuGlassColorProvider() {
        return (p05) this.d;
    }

    @Override // h87
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // h87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // h87
    public final iwb getMenuResourcesProvider() {
        return ((q05) this.e).d;
    }

    @Override // h87
    public final int getMenuRise() {
        return 0;
    }

    @Override // h87
    public final View getMenuView() {
        return null;
    }

    @Override // h87
    public final gua getOpenMenuOverlay() {
        if (this.a) {
            return (gua) this.c;
        }
        return null;
    }

    @Override // h87
    public final boolean h() {
        return true;
    }

    @Override // h87
    public final boolean i() {
        return false;
    }

    @Override // h87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // h87
    public final qm0 k(gua guaVar) {
        qm0 c = ((q05) this.e).c.e.c(guaVar, null, false);
        c.q((p05) this.d);
        js8.r(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override // h87
    public final boolean l() {
        return false;
    }

    @Override // h87
    public final void setMenuGlassFrostedProgress(float f2) {
        t45 t45Var = ((q05) this.e).c.f;
        if (t45Var != null) {
            t45Var.j(f2);
        }
        ((p05) this.d).a = f2;
    }

    @Override // mpd
    public final void zzb() {
        uje c7eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((y0e) this.e) == null) {
            try {
                IBinder b = hv3.c(context, hv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = kce.b;
                if (b == null) {
                    c7eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    c7eVar = queryLocalInterface instanceof uje ? (uje) queryLocalInterface : new c7e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                y0e Z = ((c7e) c7eVar).Z(new uy7(context), (m0f) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                r18.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new nm7("Failed to create legacy image labeler.", e);
            } catch (ev3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new nm7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                r18.a(context);
                this.a = true;
            }
        }
    }

    @Override // mpd
    public final void zzc() {
        y0e y0eVar = (y0e) this.e;
        if (y0eVar != null) {
            try {
                y0eVar.V(y0eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, yr5 yr5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new m0f(1, -1, yr5Var.a, 1);
        m55.b.getClass();
        this.d = f65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(ma4 ma4Var, ur4 ur4Var, i1c i1cVar, zrf zrfVar, boolean z) {
        this.b = ma4Var;
        this.c = ur4Var;
        this.d = i1cVar;
        this.e = zrfVar;
        this.a = z;
    }

    public z41(q05 q05Var, LinearLayout linearLayout, gua guaVar) {
        this.e = q05Var;
        this.d = new p05(v2e.l(q05Var.d));
        this.b = linearLayout;
        this.c = guaVar;
    }
}
