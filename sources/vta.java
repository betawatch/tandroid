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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ nm9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ vta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, nm9 nm9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = nm9Var;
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
        sta staVar;
        sf8[] sf8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        nm9 nm9Var = this.c;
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
                    oe6 oe6Var = (oe6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (oe6Var != null) {
                        oe6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(nm9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    sta staVar2 = (sta) obj2;
                    Set set = staVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = staVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    staVar = new sta();
                                    staVar.a = staVar2.a;
                                    staVar.b = staVar2.b;
                                    Intent[] intentArr = staVar2.c;
                                    staVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    staVar.d = staVar2.d;
                                    staVar.e = staVar2.e;
                                    staVar.f = staVar2.f;
                                    staVar.g = staVar2.g;
                                    staVar.h = staVar2.h;
                                    staVar.k = staVar2.k;
                                    staVar.l = staVar2.l;
                                    staVar.m = staVar2.m;
                                    sf8VarArr = staVar2.i;
                                    if (sf8VarArr != null) {
                                        staVar.i = (sf8[]) Arrays.copyOf(sf8VarArr, sf8VarArr.length);
                                    }
                                    if (staVar2.j != null) {
                                        staVar.j = new HashSet(staVar2.j);
                                    }
                                    persistableBundle = staVar2.n;
                                    if (persistableBundle != null) {
                                        staVar.n = persistableBundle;
                                    }
                                    staVar.h = null;
                                    if (TextUtils.isEmpty(staVar.e)) {
                                        hi6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = staVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            hi6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            yta ytaVar = new yta(staVar, str, str2);
                                            Bitmap f = str2 != null ? staVar2.h.f() : null;
                                            String str4 = staVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, ytaVar);
                                            if (f != null) {
                                                n1e n1eVar = new n1e((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                nm9 nm9Var2 = new nm9();
                                                shortcutInfoCompatSaverImpl.e.submit(new ww4((Object) nm9Var2, (Object) n1eVar, (byte) 14));
                                                oe6 oe6Var2 = (oe6) shortcutInfoCompatSaverImpl.c.put(str4, nm9Var2);
                                                if (oe6Var2 != null) {
                                                    oe6Var2.cancel(false);
                                                }
                                                nm9Var2.b(new b02(this, str4, nm9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            staVar = new sta();
                            staVar.a = staVar2.a;
                            staVar.b = staVar2.b;
                            Intent[] intentArr3 = staVar2.c;
                            staVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            staVar.d = staVar2.d;
                            staVar.e = staVar2.e;
                            staVar.f = staVar2.f;
                            staVar.g = staVar2.g;
                            staVar.h = staVar2.h;
                            staVar.k = staVar2.k;
                            staVar.l = staVar2.l;
                            staVar.m = staVar2.m;
                            sf8VarArr = staVar2.i;
                            if (sf8VarArr != null) {
                            }
                            if (staVar2.j != null) {
                            }
                            persistableBundle = staVar2.n;
                            if (persistableBundle != null) {
                            }
                            staVar.h = null;
                            if (TextUtils.isEmpty(staVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        staVar = new sta();
                        staVar.a = staVar2.a;
                        staVar.b = staVar2.b;
                        Intent[] intentArr32 = staVar2.c;
                        staVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        staVar.d = staVar2.d;
                        staVar.e = staVar2.e;
                        staVar.f = staVar2.f;
                        staVar.g = staVar2.g;
                        staVar.h = staVar2.h;
                        staVar.k = staVar2.k;
                        staVar.l = staVar2.l;
                        staVar.m = staVar2.m;
                        sf8VarArr = staVar2.i;
                        if (sf8VarArr != null) {
                        }
                        if (staVar2.j != null) {
                        }
                        persistableBundle = staVar2.n;
                        if (persistableBundle != null) {
                        }
                        staVar.h = null;
                        if (TextUtils.isEmpty(staVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(nm9Var);
                break;
        }
    }
}
