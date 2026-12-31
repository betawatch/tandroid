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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zh9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ zma(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, zh9 zh9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = zh9Var;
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
        wma wmaVar;
        kc8[] kc8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        zh9 zh9Var = this.c;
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
                    ib6 ib6Var = (ib6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (ib6Var != null) {
                        ib6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(zh9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    wma wmaVar2 = (wma) obj2;
                    Set set = wmaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = wmaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    wmaVar = new wma();
                                    wmaVar.a = wmaVar2.a;
                                    wmaVar.b = wmaVar2.b;
                                    Intent[] intentArr = wmaVar2.c;
                                    wmaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    wmaVar.d = wmaVar2.d;
                                    wmaVar.e = wmaVar2.e;
                                    wmaVar.f = wmaVar2.f;
                                    wmaVar.g = wmaVar2.g;
                                    wmaVar.h = wmaVar2.h;
                                    wmaVar.k = wmaVar2.k;
                                    wmaVar.l = wmaVar2.l;
                                    wmaVar.m = wmaVar2.m;
                                    kc8VarArr = wmaVar2.i;
                                    if (kc8VarArr != null) {
                                        wmaVar.i = (kc8[]) Arrays.copyOf(kc8VarArr, kc8VarArr.length);
                                    }
                                    if (wmaVar2.j != null) {
                                        wmaVar.j = new HashSet(wmaVar2.j);
                                    }
                                    persistableBundle = wmaVar2.n;
                                    if (persistableBundle != null) {
                                        wmaVar.n = persistableBundle;
                                    }
                                    wmaVar.h = null;
                                    if (TextUtils.isEmpty(wmaVar.e)) {
                                        qf6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = wmaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            qf6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            cna cnaVar = new cna(wmaVar, str, str2);
                                            Bitmap f = str2 != null ? wmaVar2.h.f() : null;
                                            String str4 = wmaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, cnaVar);
                                            if (f != null) {
                                                kv4 kv4Var = new kv4((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 14);
                                                zh9 zh9Var2 = new zh9();
                                                shortcutInfoCompatSaverImpl.e.submit(new hzg((Object) zh9Var2, (Object) kv4Var, (byte) 12));
                                                ib6 ib6Var2 = (ib6) shortcutInfoCompatSaverImpl.c.put(str4, zh9Var2);
                                                if (ib6Var2 != null) {
                                                    ib6Var2.cancel(false);
                                                }
                                                zh9Var2.b(new ty1(this, str4, zh9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            wmaVar = new wma();
                            wmaVar.a = wmaVar2.a;
                            wmaVar.b = wmaVar2.b;
                            Intent[] intentArr3 = wmaVar2.c;
                            wmaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            wmaVar.d = wmaVar2.d;
                            wmaVar.e = wmaVar2.e;
                            wmaVar.f = wmaVar2.f;
                            wmaVar.g = wmaVar2.g;
                            wmaVar.h = wmaVar2.h;
                            wmaVar.k = wmaVar2.k;
                            wmaVar.l = wmaVar2.l;
                            wmaVar.m = wmaVar2.m;
                            kc8VarArr = wmaVar2.i;
                            if (kc8VarArr != null) {
                            }
                            if (wmaVar2.j != null) {
                            }
                            persistableBundle = wmaVar2.n;
                            if (persistableBundle != null) {
                            }
                            wmaVar.h = null;
                            if (TextUtils.isEmpty(wmaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        wmaVar = new wma();
                        wmaVar.a = wmaVar2.a;
                        wmaVar.b = wmaVar2.b;
                        Intent[] intentArr32 = wmaVar2.c;
                        wmaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        wmaVar.d = wmaVar2.d;
                        wmaVar.e = wmaVar2.e;
                        wmaVar.f = wmaVar2.f;
                        wmaVar.g = wmaVar2.g;
                        wmaVar.h = wmaVar2.h;
                        wmaVar.k = wmaVar2.k;
                        wmaVar.l = wmaVar2.l;
                        wmaVar.m = wmaVar2.m;
                        kc8VarArr = wmaVar2.i;
                        if (kc8VarArr != null) {
                        }
                        if (wmaVar2.j != null) {
                        }
                        persistableBundle = wmaVar2.n;
                        if (persistableBundle != null) {
                        }
                        wmaVar.h = null;
                        if (TextUtils.isEmpty(wmaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(zh9Var);
                break;
        }
    }
}
