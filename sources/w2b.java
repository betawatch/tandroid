// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zu9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ w2b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, zu9 zu9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = zu9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r9 != 5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0117 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        t2b t2bVar;
        sn8[] sn8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        zu9 zu9Var = this.c;
        ArrayList arrayList = this.b;
        ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = this.d;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str3 = (String) obj;
                    shortcutInfoCompatSaverImpl.b.remove(str3);
                    xk6 xk6Var = (xk6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (xk6Var != null) {
                        xk6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(zu9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    t2b t2bVar2 = (t2b) obj2;
                    Set set = t2bVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = t2bVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    t2bVar = new t2b();
                                    t2bVar.a = t2bVar2.a;
                                    t2bVar.b = t2bVar2.b;
                                    Intent[] intentArr = t2bVar2.c;
                                    t2bVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    t2bVar.d = t2bVar2.d;
                                    t2bVar.e = t2bVar2.e;
                                    t2bVar.f = t2bVar2.f;
                                    t2bVar.g = t2bVar2.g;
                                    t2bVar.h = t2bVar2.h;
                                    t2bVar.k = t2bVar2.k;
                                    t2bVar.l = t2bVar2.l;
                                    t2bVar.m = t2bVar2.m;
                                    sn8VarArr = t2bVar2.i;
                                    if (sn8VarArr != null) {
                                        t2bVar.i = (sn8[]) Arrays.copyOf(sn8VarArr, sn8VarArr.length);
                                    }
                                    if (t2bVar2.j != null) {
                                        t2bVar.j = new HashSet(t2bVar2.j);
                                    }
                                    persistableBundle = t2bVar2.n;
                                    if (persistableBundle != null) {
                                        t2bVar.n = persistableBundle;
                                    }
                                    t2bVar.h = null;
                                    if (TextUtils.isEmpty(t2bVar.e)) {
                                        po6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = t2bVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            po6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            z2b z2bVar = new z2b(t2bVar, str, str2);
                                            Bitmap f = str2 != null ? t2bVar2.h.f() : null;
                                            String str4 = t2bVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, z2bVar);
                                            if (f != null) {
                                                z15 z15Var = new z15((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 14);
                                                zu9 zu9Var2 = new zu9();
                                                shortcutInfoCompatSaverImpl.e.submit(new sxf((Object) zu9Var2, (Object) z15Var, (byte) 12));
                                                xk6 xk6Var2 = (xk6) shortcutInfoCompatSaverImpl.c.put(str4, zu9Var2);
                                                if (xk6Var2 != null) {
                                                    xk6Var2.cancel(false);
                                                }
                                                zu9Var2.b(new q12(this, str4, zu9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            t2bVar = new t2b();
                            t2bVar.a = t2bVar2.a;
                            t2bVar.b = t2bVar2.b;
                            Intent[] intentArr3 = t2bVar2.c;
                            t2bVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            t2bVar.d = t2bVar2.d;
                            t2bVar.e = t2bVar2.e;
                            t2bVar.f = t2bVar2.f;
                            t2bVar.g = t2bVar2.g;
                            t2bVar.h = t2bVar2.h;
                            t2bVar.k = t2bVar2.k;
                            t2bVar.l = t2bVar2.l;
                            t2bVar.m = t2bVar2.m;
                            sn8VarArr = t2bVar2.i;
                            if (sn8VarArr != null) {
                            }
                            if (t2bVar2.j != null) {
                            }
                            persistableBundle = t2bVar2.n;
                            if (persistableBundle != null) {
                            }
                            t2bVar.h = null;
                            if (TextUtils.isEmpty(t2bVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        t2bVar = new t2b();
                        t2bVar.a = t2bVar2.a;
                        t2bVar.b = t2bVar2.b;
                        Intent[] intentArr32 = t2bVar2.c;
                        t2bVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        t2bVar.d = t2bVar2.d;
                        t2bVar.e = t2bVar2.e;
                        t2bVar.f = t2bVar2.f;
                        t2bVar.g = t2bVar2.g;
                        t2bVar.h = t2bVar2.h;
                        t2bVar.k = t2bVar2.k;
                        t2bVar.l = t2bVar2.l;
                        t2bVar.m = t2bVar2.m;
                        sn8VarArr = t2bVar2.i;
                        if (sn8VarArr != null) {
                        }
                        if (t2bVar2.j != null) {
                        }
                        persistableBundle = t2bVar2.n;
                        if (persistableBundle != null) {
                        }
                        t2bVar.h = null;
                        if (TextUtils.isEmpty(t2bVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(zu9Var);
                break;
        }
    }
}
