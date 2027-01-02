// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wbi {
    public static fdb a(fdb fdbVar) {
        return !(fdbVar instanceof hdb) ? fdbVar instanceof gdb ? fdbVar : fdbVar instanceof Serializable ? new gdb(fdbVar) : new hdb(fdbVar) : fdbVar;
    }
}
