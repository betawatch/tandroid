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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ cg9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ wma(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, cg9 cg9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = cg9Var;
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
        tma tmaVar;
        z88[] z88VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        cg9 cg9Var = this.c;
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
                    a96 a96Var = (a96) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (a96Var != null) {
                        a96Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(cg9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    tma tmaVar2 = (tma) obj2;
                    Set set = tmaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = tmaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    tmaVar = new tma();
                                    tmaVar.a = tmaVar2.a;
                                    tmaVar.b = tmaVar2.b;
                                    Intent[] intentArr = tmaVar2.c;
                                    tmaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    tmaVar.d = tmaVar2.d;
                                    tmaVar.e = tmaVar2.e;
                                    tmaVar.f = tmaVar2.f;
                                    tmaVar.g = tmaVar2.g;
                                    tmaVar.h = tmaVar2.h;
                                    tmaVar.k = tmaVar2.k;
                                    tmaVar.l = tmaVar2.l;
                                    tmaVar.m = tmaVar2.m;
                                    z88VarArr = tmaVar2.i;
                                    if (z88VarArr != null) {
                                        tmaVar.i = (z88[]) Arrays.copyOf(z88VarArr, z88VarArr.length);
                                    }
                                    if (tmaVar2.j != null) {
                                        tmaVar.j = new HashSet(tmaVar2.j);
                                    }
                                    persistableBundle = tmaVar2.n;
                                    if (persistableBundle != null) {
                                        tmaVar.n = persistableBundle;
                                    }
                                    tmaVar.h = null;
                                    if (TextUtils.isEmpty(tmaVar.e)) {
                                        kr5.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = tmaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            kr5.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            zma zmaVar = new zma(tmaVar, str, str2);
                                            Bitmap f = str2 != null ? tmaVar2.h.f() : null;
                                            String str4 = tmaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, zmaVar);
                                            if (f != null) {
                                                ftd ftdVar = new ftd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                cg9 cg9Var2 = new cg9();
                                                shortcutInfoCompatSaverImpl.e.submit(new ut4((Object) cg9Var2, (Object) ftdVar, (byte) 14));
                                                a96 a96Var2 = (a96) shortcutInfoCompatSaverImpl.c.put(str4, cg9Var2);
                                                if (a96Var2 != null) {
                                                    a96Var2.cancel(false);
                                                }
                                                cg9Var2.b(new xy1((Object) this, (Object) str4, (Object) cg9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            tmaVar = new tma();
                            tmaVar.a = tmaVar2.a;
                            tmaVar.b = tmaVar2.b;
                            Intent[] intentArr3 = tmaVar2.c;
                            tmaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            tmaVar.d = tmaVar2.d;
                            tmaVar.e = tmaVar2.e;
                            tmaVar.f = tmaVar2.f;
                            tmaVar.g = tmaVar2.g;
                            tmaVar.h = tmaVar2.h;
                            tmaVar.k = tmaVar2.k;
                            tmaVar.l = tmaVar2.l;
                            tmaVar.m = tmaVar2.m;
                            z88VarArr = tmaVar2.i;
                            if (z88VarArr != null) {
                            }
                            if (tmaVar2.j != null) {
                            }
                            persistableBundle = tmaVar2.n;
                            if (persistableBundle != null) {
                            }
                            tmaVar.h = null;
                            if (TextUtils.isEmpty(tmaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        tmaVar = new tma();
                        tmaVar.a = tmaVar2.a;
                        tmaVar.b = tmaVar2.b;
                        Intent[] intentArr32 = tmaVar2.c;
                        tmaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        tmaVar.d = tmaVar2.d;
                        tmaVar.e = tmaVar2.e;
                        tmaVar.f = tmaVar2.f;
                        tmaVar.g = tmaVar2.g;
                        tmaVar.h = tmaVar2.h;
                        tmaVar.k = tmaVar2.k;
                        tmaVar.l = tmaVar2.l;
                        tmaVar.m = tmaVar2.m;
                        z88VarArr = tmaVar2.i;
                        if (z88VarArr != null) {
                        }
                        if (tmaVar2.j != null) {
                        }
                        persistableBundle = tmaVar2.n;
                        if (persistableBundle != null) {
                        }
                        tmaVar.h = null;
                        if (TextUtils.isEmpty(tmaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(cg9Var);
                break;
        }
    }
}
