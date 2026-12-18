// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vtd implements am8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ iga b;

    public vtd(iga igaVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(igaVar);
        this.b = igaVar;
    }

    @Override // am8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
