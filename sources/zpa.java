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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ cj9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ zpa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, cj9 cj9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = cj9Var;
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
        wpa wpaVar;
        ac8[] ac8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        cj9 cj9Var = this.c;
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
                    ub6 ub6Var = (ub6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (ub6Var != null) {
                        ub6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(cj9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    wpa wpaVar2 = (wpa) obj2;
                    Set set = wpaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = wpaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    wpaVar = new wpa();
                                    wpaVar.a = wpaVar2.a;
                                    wpaVar.b = wpaVar2.b;
                                    Intent[] intentArr = wpaVar2.c;
                                    wpaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    wpaVar.d = wpaVar2.d;
                                    wpaVar.e = wpaVar2.e;
                                    wpaVar.f = wpaVar2.f;
                                    wpaVar.g = wpaVar2.g;
                                    wpaVar.h = wpaVar2.h;
                                    wpaVar.k = wpaVar2.k;
                                    wpaVar.l = wpaVar2.l;
                                    wpaVar.m = wpaVar2.m;
                                    ac8VarArr = wpaVar2.i;
                                    if (ac8VarArr != null) {
                                        wpaVar.i = (ac8[]) Arrays.copyOf(ac8VarArr, ac8VarArr.length);
                                    }
                                    if (wpaVar2.j != null) {
                                        wpaVar.j = new HashSet(wpaVar2.j);
                                    }
                                    persistableBundle = wpaVar2.n;
                                    if (persistableBundle != null) {
                                        wpaVar.n = persistableBundle;
                                    }
                                    wpaVar.h = null;
                                    if (TextUtils.isEmpty(wpaVar.e)) {
                                        nf6.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = wpaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            nf6.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            dqa dqaVar = new dqa(wpaVar, str, str2);
                                            Bitmap f = str2 != null ? wpaVar2.h.f() : null;
                                            String str4 = wpaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, dqaVar);
                                            if (f != null) {
                                                cxd cxdVar = new cxd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                cj9 cj9Var2 = new cj9();
                                                shortcutInfoCompatSaverImpl.e.submit(new ov4((Object) cj9Var2, (Object) cxdVar, (byte) 14));
                                                ub6 ub6Var2 = (ub6) shortcutInfoCompatSaverImpl.c.put(str4, cj9Var2);
                                                if (ub6Var2 != null) {
                                                    ub6Var2.cancel(false);
                                                }
                                                cj9Var2.b(new wz1(this, str4, cj9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            wpaVar = new wpa();
                            wpaVar.a = wpaVar2.a;
                            wpaVar.b = wpaVar2.b;
                            Intent[] intentArr3 = wpaVar2.c;
                            wpaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            wpaVar.d = wpaVar2.d;
                            wpaVar.e = wpaVar2.e;
                            wpaVar.f = wpaVar2.f;
                            wpaVar.g = wpaVar2.g;
                            wpaVar.h = wpaVar2.h;
                            wpaVar.k = wpaVar2.k;
                            wpaVar.l = wpaVar2.l;
                            wpaVar.m = wpaVar2.m;
                            ac8VarArr = wpaVar2.i;
                            if (ac8VarArr != null) {
                            }
                            if (wpaVar2.j != null) {
                            }
                            persistableBundle = wpaVar2.n;
                            if (persistableBundle != null) {
                            }
                            wpaVar.h = null;
                            if (TextUtils.isEmpty(wpaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        wpaVar = new wpa();
                        wpaVar.a = wpaVar2.a;
                        wpaVar.b = wpaVar2.b;
                        Intent[] intentArr32 = wpaVar2.c;
                        wpaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        wpaVar.d = wpaVar2.d;
                        wpaVar.e = wpaVar2.e;
                        wpaVar.f = wpaVar2.f;
                        wpaVar.g = wpaVar2.g;
                        wpaVar.h = wpaVar2.h;
                        wpaVar.k = wpaVar2.k;
                        wpaVar.l = wpaVar2.l;
                        wpaVar.m = wpaVar2.m;
                        ac8VarArr = wpaVar2.i;
                        if (ac8VarArr != null) {
                        }
                        if (wpaVar2.j != null) {
                        }
                        persistableBundle = wpaVar2.n;
                        if (persistableBundle != null) {
                        }
                        wpaVar.h = null;
                        if (TextUtils.isEmpty(wpaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(cj9Var);
                break;
        }
    }
}
