// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zz6 {
    public ArrayList a = new ArrayList();

    public final void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (str == null) {
                of6.i("category must not be null");
                return;
            }
            ArrayList arrayList2 = this.a;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.a = arrayList2;
            }
            if (!arrayList2.contains(str)) {
                this.a.add(str);
            }
        }
    }

    public final a07 b() {
        if (this.a == null) {
            return a07.c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", this.a);
        return new a07(bundle, this.a);
    }

    public final void c(StringBuilder sb) {
        sb.append(((Boolean) jg4.l(1, this.a)).booleanValue() ? "</ol>" : "</ul>");
    }

    public final void d(StringBuilder sb) {
        while (!this.a.isEmpty()) {
            c(sb);
        }
    }
}
