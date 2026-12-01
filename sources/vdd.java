// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vdd implements ab8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ pob b;

    public vdd(pob pobVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(pobVar);
        this.b = pobVar;
    }

    @Override // ab8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
