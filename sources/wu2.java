// default package

import java.util.Comparator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wu2(gg7 gg7Var, int i, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x011b, code lost:
    
        if (r5 <= 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
    
        if (r5 <= 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c2, code lost:
    
        if (r5 <= 0) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010b A[ADDED_TO_REGION] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b = this.a;
        int i7 = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                s8d b2 = gg7Var.b2(Long.valueOf(((jub) obj2).user_id));
                s8d b22 = gg7Var.b2(Long.valueOf(((jub) obj).user_id));
                if (b2 != null) {
                    if (b2.self) {
                        i = i7 + 50000;
                    } else {
                        t9d t9dVar = b2.status;
                        if (t9dVar != null) {
                            i = t9dVar.expires;
                        }
                    }
                    if (b22 != null) {
                        if (b22.self) {
                            i2 = i7 + 50000;
                        } else {
                            t9d t9dVar2 = b22.status;
                            if (t9dVar2 != null) {
                                i2 = t9dVar2.expires;
                            }
                        }
                        if (i > 0 || i2 <= 0) {
                            if (i < 0) {
                                if (i2 < 0) {
                                    if (i <= i2) {
                                        if (i >= i2) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            if (i == 0 || i2 == 0) {
                                if ((i2 < 0 || i <= 0) && (i2 != 0 || i == 0)) {
                                }
                            }
                        } else if (i <= i2) {
                            if (i >= i2) {
                            }
                        }
                    }
                    i2 = 0;
                    if (i > 0) {
                    }
                    if (i < 0) {
                    }
                    if (i == 0) {
                    }
                    if (i2 < 0) {
                    }
                }
                i = 0;
                if (b22 != null) {
                }
                i2 = 0;
                if (i > 0) {
                }
                if (i < 0) {
                }
                if (i == 0) {
                }
                if (i2 < 0) {
                }
                break;
            case 1:
                s8d b23 = gg7Var.b2(Long.valueOf(((jub) obj2).user_id));
                s8d b24 = gg7Var.b2(Long.valueOf(((jub) obj).user_id));
                if (b23 != null) {
                    if (b23.self) {
                        i3 = i7 + 50000;
                    } else {
                        t9d t9dVar3 = b23.status;
                        if (t9dVar3 != null) {
                            i3 = t9dVar3.expires;
                        }
                    }
                    if (b24 != null) {
                        if (b24.self) {
                            i4 = i7 + 50000;
                        } else {
                            t9d t9dVar4 = b24.status;
                            if (t9dVar4 != null) {
                                i4 = t9dVar4.expires;
                            }
                        }
                        if (i3 > 0 || i4 <= 0) {
                            if (i3 < 0) {
                                if (i4 < 0) {
                                    if (i3 <= i4) {
                                        if (i3 >= i4) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            if (i3 == 0 || i4 == 0) {
                                if (i4 >= 0 && i3 == 0) {
                                }
                            }
                        } else if (i3 <= i4) {
                            if (i3 >= i4) {
                            }
                        }
                    }
                    i4 = 0;
                    if (i3 > 0) {
                    }
                    if (i3 < 0) {
                    }
                    if (i3 == 0) {
                    }
                    if (i4 >= 0) {
                    }
                }
                i3 = 0;
                if (b24 != null) {
                }
                i4 = 0;
                if (i3 > 0) {
                }
                if (i3 < 0) {
                }
                if (i3 == 0) {
                }
                if (i4 >= 0) {
                }
                break;
            default:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                s8d b25 = tLObject2 instanceof jub ? gg7Var.b2(Long.valueOf(((jub) tLObject2).user_id)) : null;
                s8d b26 = tLObject instanceof jub ? gg7Var.b2(Long.valueOf(((jub) tLObject).user_id)) : null;
                if (b25 != null) {
                    if (b25.self) {
                        i5 = i7 + 50000;
                    } else {
                        t9d t9dVar5 = b25.status;
                        if (t9dVar5 != null) {
                            i5 = t9dVar5.expires;
                        }
                    }
                    if (b26 != null) {
                        if (b26.self) {
                            i6 = i7 + 50000;
                        } else {
                            t9d t9dVar6 = b26.status;
                            if (t9dVar6 != null) {
                                i6 = t9dVar6.expires;
                            }
                        }
                        if (i5 > 0 || i6 <= 0) {
                            if (i5 < 0) {
                                if (i6 < 0) {
                                    if (i5 <= i6) {
                                        if (i5 >= i6) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            if (i5 == 0 || i6 == 0) {
                                if (i6 >= 0 && i5 == 0) {
                                }
                            }
                        } else if (i5 <= i6) {
                            if (i5 >= i6) {
                            }
                        }
                    }
                    i6 = 0;
                    if (i5 > 0) {
                    }
                    if (i5 < 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (i6 >= 0) {
                    }
                }
                i5 = 0;
                if (b26 != null) {
                }
                i6 = 0;
                if (i5 > 0) {
                }
                if (i5 < 0) {
                }
                if (i5 == 0) {
                }
                if (i6 >= 0) {
                }
                break;
        }
        return 1;
    }
}
