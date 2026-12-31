// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zze {
    public static volatile zze[] e = new zze[4];
    public static final Object[] f = new Object[4];
    public final int a;
    public boolean b;
    public boolean c;
    public final ArrayList d = new ArrayList();

    static {
        for (int i = 0; i < 4; i++) {
            f[i] = new Object();
        }
    }

    public zze(int i) {
        this.a = i;
    }

    public static zze b(int i) {
        zze zzeVar;
        zze zzeVar2 = e[i];
        if (zzeVar2 != null) {
            return zzeVar2;
        }
        synchronized (f[i]) {
            zzeVar = e[i];
            if (zzeVar == null) {
                zze[] zzeVarArr = e;
                zze zzeVar3 = new zze(i);
                zzeVarArr[i] = zzeVar3;
                zzeVar = zzeVar3;
            }
        }
        return zzeVar;
    }

    public static String d(l1d l1dVar, boolean z) {
        if (l1dVar == null) {
            return null;
        }
        String str = l1dVar.name;
        if (!z) {
            return str;
        }
        return str + ", " + f(l1dVar);
    }

    public static String f(l1d l1dVar) {
        int i = l1dVar.utc_offset;
        if (i == 0) {
            return "GMT";
        }
        String concat = "GMT".concat(i < 0 ? "-" : "+");
        int abs = Math.abs(l1dVar.utc_offset) / 60;
        int i2 = abs / 60;
        int i3 = abs % 60;
        StringBuilder sb = new StringBuilder(concat);
        sb.append(i2 < 10 ? "0" : "");
        sb.append(i2);
        StringBuilder sb2 = new StringBuilder(sb.toString().concat(":"));
        sb2.append(i3 < 10 ? "0" : "");
        sb2.append(i3);
        return sb2.toString();
    }

    public final l1d a(String str) {
        if (str == null) {
            return null;
        }
        g();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return null;
            }
            l1d l1dVar = (l1d) arrayList.get(i);
            if (TextUtils.equals(l1dVar.id, str)) {
                return l1dVar;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c() {
        ZoneId systemDefault = ZoneId.systemDefault();
        String id = systemDefault != null ? systemDefault.getId() : null;
        if (this.b || !this.c) {
            g();
            return id;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                int totalSeconds = systemDefault != null ? systemDefault.getRules().getOffset(Instant.now()).getTotalSeconds() : 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l1d l1dVar = (l1d) arrayList.get(i2);
                    if (totalSeconds == l1dVar.utc_offset) {
                        return l1dVar.id;
                    }
                }
                if (!arrayList.isEmpty()) {
                    return ((l1d) arrayList.get(0)).id;
                }
            } else {
                if (TextUtils.equals(((l1d) arrayList.get(i)).id, id)) {
                    break;
                }
                i++;
            }
        }
    }

    public final String e(String str, boolean z) {
        String str2;
        l1d a = a(str);
        if (a != null) {
            return d(a, z);
        }
        ZoneId of = ZoneId.of(str);
        if (of == null) {
            return "";
        }
        if (z) {
            String displayName = of.getRules().getOffset(Instant.now()).getDisplayName(TextStyle.FULL, rf6.D0().y);
            str2 = "GMT";
            if (displayName.length() != 1 || displayName.charAt(0) != 'Z') {
                str2 = "GMT".concat(displayName);
            }
        } else {
            str2 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(of.getId().replace("/", ", ").replace("_", " "));
        sb.append(str2 != null ? ", ".concat(str2) : "");
        return sb.toString();
    }

    public final void g() {
        if (this.b || this.c) {
            return;
        }
        this.b = true;
        int i = this.a;
        SharedPreferences sharedPreferences = gg7.w1(i).d4;
        skd skdVar = null;
        String string = sharedPreferences.getString("timezones", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            skdVar = skd.a(serializedData, serializedData.readInt32(false), false);
        }
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (skdVar != null) {
            arrayList.addAll(skdVar.timezones);
        }
        ws7.f(i).k(ws7.x3, new Object[0]);
        z6e z6eVar = new z6e();
        z6eVar.hash = skdVar != null ? skdVar.hash : 0;
        ConnectionsManager.getInstance(i).sendRequest(z6eVar, new boa(this, sharedPreferences, (byte) 20));
    }
}
