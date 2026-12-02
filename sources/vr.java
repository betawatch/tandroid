// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vr extends c4 {
    public static final Parcelable.Creator<vr> CREATOR = new sqd(27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public vr(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = str3;
        this.e = uri;
        this.f = str4;
        this.h = str5;
        this.n = bool;
        this.r = bool2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vr)) {
            return false;
        }
        vr vrVar = (vr) obj;
        return ee1.d(this.a, vrVar.a) && ee1.d(this.b, vrVar.b) && ee1.d(this.c, vrVar.c) && ee1.d(this.d, vrVar.d) && ee1.d(this.e, vrVar.e) && ee1.d(this.f, vrVar.f) && ee1.d(this.h, vrVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        ArrayList arrayList = this.c;
        int size = arrayList == null ? 0 : arrayList.size();
        String valueOf = String.valueOf(this.e);
        StringBuilder m = psb.m("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        m.append(size);
        m.append(", senderAppIdentifier: ");
        m.append(this.d);
        m.append(", senderAppLaunchUrl: ");
        rw6.v(m, valueOf, ", iconUrl: ", this.f, ", type: ");
        m.append(this.h);
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        y3f.l(parcel, 6, this.d);
        y3f.k(parcel, 7, this.e, i);
        y3f.l(parcel, 8, this.f);
        y3f.l(parcel, 9, this.h);
        y3f.a(parcel, 10, this.n);
        y3f.a(parcel, 11, this.r);
        y3f.s(parcel, r);
    }
}
