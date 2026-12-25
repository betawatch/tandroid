// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zud implements mm8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ t7b b;

    public zud(t7b t7bVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(t7bVar);
        this.b = t7bVar;
    }

    @Override // mm8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
