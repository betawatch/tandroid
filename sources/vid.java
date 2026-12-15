// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vid implements ef8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ bza b;

    public vid(bza bzaVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(bzaVar);
        this.b = bzaVar;
    }

    @Override // ef8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
